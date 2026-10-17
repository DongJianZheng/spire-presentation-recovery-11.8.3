package com.spire.presentation.drawing.transition;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.packages.sprbvh;
import com.spire.presentation.packages.sprcep;
import com.spire.presentation.packages.spredz;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprnbr;
import com.spire.presentation.packages.sprnfr;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprqer;
import com.spire.presentation.packages.sprqkz;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprxcr;
import com.spire.presentation.packages.spryfz;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class SlideShowTransition {
   public long spr_uFE3B_;
   public String spr_u203B_;
   public String spr_u00A7_;
   public TransitionSpeed spr_u2046_;
   private boolean spr_u2122_;
   public Transition spr_u2021_ = new Transition(TransitionType.NONE);
   public TransitionSoundMode spr_u2022_;
   private static final sprusca spr_u00AE_;
   public byte[] spr_u00A9_;
   public ActiveSlide spr_u2019_;
   public ExtensionList spr_u00B6_;
   public static final String spr_u201C_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/audio";
   private boolean spr_u2018_;
   public long spr_u2020_;
   private boolean spr_u2026_;
   private static final String spr_u203C_ = "transition";
   private boolean spr_u201D_;
   public boolean spr_u2031_ = true;

   public TransitionType getType() {
      return this.spr_u2021_.spr_u2031_;
   }

   public boolean getLoop() {
      return this.spr_u2122_;
   }

   public long getAdvanceAfterTime() {
      return this.spr_uFE3B_;
   }

   public void setWavData(byte[] abyte) {
      this.spr_u201D_ = true;
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u00A9_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u00A9_, 0, abyte.length);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long getDuration() {
      if (this.spr_u2020_ != 2147483647L) {
         return this.spr_u2020_ == 0L ? 1L : this.spr_u2020_;
      }

      switch (sprqer.spr_u2031_[this.spr_u2046_.ordinal()]) {
         case 1:
         default:
            return 500L;
         case 2:

            return 750L;
         case 3:
            return 1000L;
      }
   }

   public void setSoundMode(TransitionSoundMode transitionsoundmode) {
      this.spr_u2022_ = transitionsoundmode;
   }

   public SlideShowTransition(sprhfr sprhfr, ActiveSlide activeslide) throws Exception {
      this.spr_u2046_ = TransitionSpeed.FAST;
      this.spr_u2020_ = 2147483647L;
      this.spr_uFE3B_ = 0L;
      this.spr_u2026_ = false;
      this.spr_u2018_ = false;
      this.spr_u2122_ = false;
      this.spr_u203B_ = "";
      this.spr_u2022_ = TransitionSoundMode.NONE;
      this.spr_u201D_ = false;
      this.spr_u2019_ = activeslide;
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public boolean getBuiltInSound() {
      return this.spr_u2018_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setType(TransitionType transitiontype) {
      SlideShowTransition slideshowtransition1;
      switch (sprqer.spr_u203C_[transitiontype.ordinal()]) {
         case 1:
            slideshowtransition1 = this;


            this.spr_u2021_ = new BlindsSlideTransition(TransitionType.BLINDS);
            break;
         case 2:
            slideshowtransition1 = this;
            this.spr_u2021_ = new BlindsSlideTransition(TransitionType.CHECKER);
            break;
         case 3:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprxcr(TransitionType.CIRCLE);
            break;
         case 4:
            slideshowtransition1 = this;
            this.spr_u2021_ = new BlindsSlideTransition(TransitionType.COMB);
            break;
         case 5:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprnfr(TransitionType.COVER);
            break;
         case 6:
            slideshowtransition1 = this;
            this.spr_u2021_ = new OptionalBlackTransition(TransitionType.CUT);
            break;
         case 7:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprxcr(TransitionType.DIAMOND);
            break;
         case 8:
            slideshowtransition1 = this;
            this.spr_u2021_ = new OptionalBlackTransition(TransitionType.FADE);
            break;
         case 9:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprxcr(TransitionType.F_LASH);
            break;
         case 10:
            slideshowtransition1 = this;
            this.spr_u2021_ = new GlitterTransition(TransitionType.GLITTER);
            break;
         case 11:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprxcr(TransitionType.HONEYCOMB);
            break;
         case 12:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprxcr(TransitionType.NEWSFLASH);
            break;
         case 13:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprxcr(TransitionType.PLUS);
            break;
         case 14:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprnfr(TransitionType.PULL);
            break;
         case 15:
            slideshowtransition1 = this;
            this.spr_u2021_ = new SideDirectionTransition(TransitionType.PUSH);
            break;
         case 16:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprxcr(TransitionType.RANDOM);
            break;
         case 17:
            slideshowtransition1 = this;
            this.spr_u2021_ = new BlindsSlideTransition(TransitionType.RANDOM_BAR);
            break;
         case 18:
            slideshowtransition1 = this;
            this.spr_u2021_ = new StripsSlideTransition(TransitionType.RIPPLE);
            break;
         case 19:
            slideshowtransition1 = this;
            this.spr_u2021_ = new SplitSlideTransition(TransitionType.SPLIT);
            break;
         case 20:
            slideshowtransition1 = this;
            this.spr_u2021_ = new StripsSlideTransition(TransitionType.STRIPS);
            break;
         case 21:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprxcr(TransitionType.WEDGE);
            break;
         case 22:
            slideshowtransition1 = this;
            this.spr_u2021_ = new WheelSlideTransition(TransitionType.WHEEL);
            break;
         case 23:
            slideshowtransition1 = this;
            this.spr_u2021_ = new SideDirectionTransition(TransitionType.WIPE);
            break;
         case 24:
            slideshowtransition1 = this;
            this.spr_u2021_ = new ZoomSlideTransition(TransitionType.WARP);
            break;
         case 25:
            slideshowtransition1 = this;
            this.spr_u2021_ = new ZoomSlideTransition(TransitionType.WARP);
            break;
         case 26:
            slideshowtransition1 = this;
            this.spr_u2021_ = new SideDirectionTransition(TransitionType.CUBE);
            break;
         case 27:
            slideshowtransition1 = this;
            this.spr_u2021_ = new SideDirectionTransition(TransitionType.BOX);
            break;
         case 28:
            slideshowtransition1 = this;
            this.spr_u2021_ = new SideDirectionTransition(TransitionType.VORTEX);
            break;
         case 29:
            slideshowtransition1 = this;
            this.spr_u2021_ = new SideDirectionTransition(TransitionType.ORBIT);
            break;
         case 30:
            slideshowtransition1 = this;
            this.spr_u2021_ = new SideDirectionTransition(TransitionType.ROTATE);
            break;
         case 31:
            slideshowtransition1 = this;
            this.spr_u2021_ = new SideDirectionTransition(TransitionType.PAN);
            break;
         case 32:
            slideshowtransition1 = this;
            this.spr_u2021_ = new BlindsSlideTransition(TransitionType.DOORS);
            break;
         case 33:
            slideshowtransition1 = this;
            this.spr_u2021_ = new BlindsSlideTransition(TransitionType.WINDOW);
            break;
         case 34:
            slideshowtransition1 = this;
            this.spr_u2021_ = new LRTransition(TransitionType.CONVEYOR);
            break;
         case 35:
            slideshowtransition1 = this;
            this.spr_u2021_ = new LRTransition(TransitionType.FLIP);
            break;
         case 36:
            slideshowtransition1 = this;
            this.spr_u2021_ = new LRTransition(TransitionType.SWITCH);
            break;
         case 37:
            slideshowtransition1 = this;
            this.spr_u2021_ = new LRTransition(TransitionType.GALLERY);
            break;
         case 38:
            slideshowtransition1 = this;
            this.spr_u2021_ = new LRTransition(TransitionType.FERRIS);
            break;
         case 39:
            slideshowtransition1 = this;
            this.spr_u2021_ = new ShredTransition(TransitionType.SHRED);
            break;
         case 40:
            slideshowtransition1 = this;
            this.spr_u2021_ = new FlythroughTransition(TransitionType.FLYTHROUGH);
            break;
         case 41:
            slideshowtransition1 = this;
            this.spr_u2021_ = new RevealTransition(TransitionType.REVEAL);
            break;
         case 42:
            slideshowtransition1 = this;
            this.spr_u2021_ = new InvXTransition(TransitionType.FALL_OVER);
            break;
         case 43:
            slideshowtransition1 = this;
            this.spr_u2021_ = new InvXTransition(TransitionType.AIRPLANE);
            break;
         case 44:
            slideshowtransition1 = this;
            this.spr_u2021_ = new InvXTransition(TransitionType.ORIGAMI);
            break;
         case 45:
            slideshowtransition1 = this;
            this.spr_u2021_ = new InvXTransition(TransitionType.DRAPE);
            break;
         case 46:
            slideshowtransition1 = this;
            this.spr_u2021_ = new InvXTransition(TransitionType.PAGE_CURL_DOUBLE);
            break;
         case 47:
            slideshowtransition1 = this;
            this.spr_u2021_ = new InvXTransition(TransitionType.PEEL_OFF);
            break;
         case 48:
            slideshowtransition1 = this;
            this.spr_u2021_ = new InvXTransition(TransitionType.WIND);
            break;
         case 49:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprxcr(TransitionType.PRESTIGE);
            break;
         case 50:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprxcr(TransitionType.CRUSH);
            break;
         case 51:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprxcr(TransitionType.CURTAINS);
            break;
         case 52:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprxcr(TransitionType.FRACTURE);
            break;
         case 53:
         default:
            slideshowtransition1 = this;
            break;
         case 54:
            slideshowtransition1 = this;
            this.spr_u2021_ = new sprnbr(TransitionType.MORPH);
      }

      slideshowtransition1.spr_u00B6_ = null;
   }

   public void setOption(Object object) {
      if (this.spr_u2021_ != null) {
         if (this.spr_u2021_ instanceof BlindsSlideTransition && object instanceof TransitionDirection) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, BlindsSlideTransition.class).setDirection((TransitionDirection)object);
         } else if (this.spr_u2021_ instanceof sprnfr && object instanceof TransitionEightDirection) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */((TransitionEightDirection)object);
         } else if (this.spr_u2021_ instanceof OptionalBlackTransition && object instanceof Boolean) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, OptionalBlackTransition.class).setFromBlack((Boolean)object);
         } else if (this.spr_u2021_ instanceof SideDirectionTransition && object instanceof TransitionSideDirectionType) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, SideDirectionTransition.class).setDirection((TransitionSideDirectionType)object);
         } else if (this.spr_u2021_ instanceof SplitSlideTransition && object instanceof TransitionSplitDirection) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, SplitSlideTransition.class).setDirection((TransitionSplitDirection)object);
         } else if (this.spr_u2021_ instanceof StripsSlideTransition && object instanceof TransitionCornerDirection) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, StripsSlideTransition.class).setDirection((TransitionCornerDirection)object);
         } else if (this.spr_u2021_ instanceof ZoomSlideTransition && object instanceof TransitionInOutDirection) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, ZoomSlideTransition.class).setDirection((TransitionInOutDirection)object);
         } else if (this.spr_u2021_ instanceof GlitterTransition && object instanceof GlitterTransitionDirection) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, GlitterTransition.class).setDirection((GlitterTransitionDirection)object);
         } else if (this.spr_u2021_ instanceof LRTransition && object instanceof TransitionTwoDirection) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, LRTransition.class).setDirection((TransitionTwoDirection)object);
         } else if (this.spr_u2021_ instanceof ShredTransition && object instanceof TransitionShredInOutDirection) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, ShredTransition.class).setDirection((TransitionShredInOutDirection)object);
         } else if (this.spr_u2021_ instanceof FlythroughTransition && object instanceof TransitionFlythroughInOutDirection) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, FlythroughTransition.class).setDirection((TransitionFlythroughInOutDirection)object);
         } else if (this.spr_u2021_ instanceof RevealTransition && object instanceof TransitionRevealLRDirection) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, RevealTransition.class).setDirection((TransitionRevealLRDirection)object);
         } else if (this.spr_u2021_ instanceof InvXTransition && object instanceof Boolean) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, InvXTransition.class).isNotDefaultXDirection((Boolean)object);
         }
      }
   }

   public TransitionSoundMode getSoundMode() {
      return this.spr_u2022_;
   }

   public void setLoop(boolean i) {
      this.spr_u2122_ = (boolean)i;
   }

   public byte[] getWavData() {
      return this.spr_u00A9_;
   }

   public boolean getAdvanceOnClick() {
      return this.spr_u2031_;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) throws Exception {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("transition", sprnxy.spr_u201D_)) == null) {
         sprhfr ax;
         if ((ax = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("AlternateContent", "http://schemas.openxmlformats.org/markup-compatibility/2006")) == null) {
            return;
         }

         sprhfr axx;
         if ((axx = ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("Choice", "http://schemas.openxmlformats.org/markup-compatibility/2006")) != null) {
            if ((sprhfrx = axx.spr_u2120__u253A_/* $VF was: spr℠┺ */("transition", sprnxy.spr_u201D_)) != null) {
               this.spr_u2020_ = sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("dur", "http://schemas.microsoft.com/office/powerpoint/2010/main", Integer.MAX_VALUE);

               Iterator iterator = sprhfrx.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();
               while (iterator.hasNext()) {
                  sprhfr sprhfrxxxx = (sprhfr)iterator.next();
                  switch (spr_u00AE_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfrxxxx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                     case 0:

                        this.spr_u2021_ = new sprxcr(TransitionType.HONEYCOMB);
                        break;
                     case 1:
                        this.spr_u2021_ = new sprxcr(TransitionType.F_LASH);
                        break;
                     case 2:
                        this.spr_u2021_ = new StripsSlideTransition(TransitionType.RIPPLE);
                        break;
                     case 3:
                        this.spr_u2021_ = new SideDirectionTransition(TransitionType.PAN);
                        break;
                     case 4:
                        this.spr_u2021_ = new SideDirectionTransition(TransitionType.VORTEX);
                        break;
                     case 5:
                        this.spr_u2021_ = new SideDirectionTransition(TransitionType.CUBE);
                        break;
                     case 6:
                        this.spr_u2021_ = new BlindsSlideTransition(TransitionType.DOORS);
                        break;
                     case 7:
                        this.spr_u2021_ = new BlindsSlideTransition(TransitionType.WINDOW);
                        break;
                     case 8:
                        this.spr_u2021_ = new ZoomSlideTransition(TransitionType.WARP);
                        break;
                     case 9:
                        this.spr_u2021_ = new GlitterTransition(TransitionType.GLITTER);
                        break;
                     case 10:
                        this.spr_u2021_ = new LRTransition(TransitionType.CONVEYOR);
                        break;
                     case 11:
                        this.spr_u2021_ = new LRTransition(TransitionType.FLIP);
                        break;
                     case 12:
                        this.spr_u2021_ = new LRTransition(TransitionType.SWITCH);
                        break;
                     case 13:
                        this.spr_u2021_ = new LRTransition(TransitionType.GALLERY);
                        break;
                     case 14:
                        this.spr_u2021_ = new LRTransition(TransitionType.FERRIS);
                        break;
                     case 15:
                        this.spr_u2021_ = new ShredTransition(TransitionType.SHRED);
                        break;
                     case 16:
                        this.spr_u2021_ = new FlythroughTransition(TransitionType.FLYTHROUGH);
                        break;
                     case 17:
                        this.spr_u2021_ = new RevealTransition(TransitionType.REVEAL);
                        break;
                     case 18:
                        String s = sprhfrxxxx.spr_u258A__u253B_/* $VF was: spr▊┻ */("prst", "", "fallOver");
                        if ("fallOver".equals(s)) {
                           this.spr_u2021_ = new InvXTransition(TransitionType.FALL_OVER);
                        } else if ("drape".equals(s)) {
                           this.spr_u2021_ = new InvXTransition(TransitionType.DRAPE);
                        } else if ("origami".equals(s)) {
                           this.spr_u2021_ = new InvXTransition(TransitionType.ORIGAMI);
                        } else if ("airplane".equals(s)) {
                           this.spr_u2021_ = new InvXTransition(TransitionType.AIRPLANE);
                        } else if ("pageCurlDouble".equals(s)) {
                           this.spr_u2021_ = new InvXTransition(TransitionType.PAGE_CURL_DOUBLE);
                        } else if ("peelOff".equals(s)) {
                           this.spr_u2021_ = new InvXTransition(TransitionType.PEEL_OFF);
                        } else if ("wind".equals(s)) {
                           this.spr_u2021_ = new InvXTransition(TransitionType.WIND);
                        } else if ("curtains".equals(s)) {
                           this.spr_u2021_ = new sprxcr(TransitionType.CURTAINS);
                        } else if ("crush".equals(s)) {
                           this.spr_u2021_ = new sprxcr(TransitionType.CRUSH);
                        } else if ("prestige".equals(s)) {
                           this.spr_u2021_ = new sprxcr(TransitionType.PRESTIGE);
                        } else if ("fracture".equals(s)) {
                           this.spr_u2021_ = new sprxcr(TransitionType.FRACTURE);
                        } else {
                           this.spr_u2021_ = new InvXTransition(TransitionType.FALL_OVER);
                        }
                        break;
                     case 19:
                        this.spr_u2021_ = new sprnbr(TransitionType.MORPH);
                  }
               }
            } else {
               sprhfr sprhfrxxxx;
               if ((sprhfrxxxx = ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("Fallback", "http://schemas.openxmlformats.org/markup-compatibility/2006")) == null) {
                  return;
               }

               if ((sprhfrx = sprhfrxxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("transition", sprnxy.spr_u201D_)) == null) {
                  return;
               }
            }
         } else {
            sprhfr sprhfrxxxx;
            if ((sprhfrxxxx = ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("Fallback", "http://schemas.openxmlformats.org/markup-compatibility/2006")) == null) {
               return;
            }

            if ((sprhfrx = sprhfrxxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("transition", sprnxy.spr_u201D_)) == null) {
               return;
            }
         }
      }

      Iterator iterator2 = sprhfrx.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();
      while (iterator2.hasNext()) {
         sprhfr sprhfrxx = (sprhfr)iterator2.next();
         switch (spr_u00AE_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfrxx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            case 19:

               this.spr_u2021_ = new BlindsSlideTransition(TransitionType.BLINDS);
               break;
            case 20:
               this.spr_u2021_ = new BlindsSlideTransition(TransitionType.CHECKER);
               break;
            case 21:
               this.spr_u2021_ = new sprxcr(TransitionType.CIRCLE);
               break;
            case 22:
               this.spr_u2021_ = new BlindsSlideTransition(TransitionType.COMB);
               break;
            case 23:
               this.spr_u2021_ = new sprnfr(TransitionType.COVER);
               break;
            case 24:
               this.spr_u2021_ = new OptionalBlackTransition(TransitionType.CUT);
               break;
            case 25:
               this.spr_u2021_ = new sprxcr(TransitionType.DIAMOND);
               break;
            case 26:
               this.spr_u2021_ = new OptionalBlackTransition(TransitionType.FADE);
               break;
            case 27:
               this.spr_u2021_ = new sprxcr(TransitionType.NEWSFLASH);
               break;
            case 28:
               this.spr_u2021_ = new sprxcr(TransitionType.PLUS);
               break;
            case 29:
               this.spr_u2021_ = new SideDirectionTransition(TransitionType.PUSH);
               break;
            case 30:
               this.spr_u2021_ = new sprxcr(TransitionType.RANDOM);
               break;
            case 31:
               this.spr_u2021_ = new BlindsSlideTransition(TransitionType.RANDOM_BAR);
               break;
            case 32:
               this.spr_u2021_ = new SplitSlideTransition(TransitionType.SPLIT);
               break;
            case 33:
               this.spr_u2021_ = new StripsSlideTransition(TransitionType.STRIPS);
               break;
            case 34:
               this.spr_u2021_ = new sprxcr(TransitionType.WEDGE);
               break;
            case 35:
               this.spr_u2021_ = new WheelSlideTransition(TransitionType.WHEEL);
               break;
            case 36:
               this.spr_u2021_ = new SideDirectionTransition(TransitionType.WIPE);
               break;
            case 37:
               this.spr_u2021_ = new ZoomSlideTransition(TransitionType.ZOOM);
               break;
            case 38:
               this.spr_u2021_ = new sprxcr(TransitionType.DISSOLVE);
               break;
            case 39:
               this.spr_u2021_ = new sprnfr(TransitionType.PULL);
               break;
            case 40:
               if (sprhfrxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("endSnd", sprnxy.spr_u201D_) != null) {
                  this.setSoundMode(TransitionSoundMode.STOP_PREVOIUS_SOUND);
               } else {
                  if ((sprhfrx = sprhfrxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("stSnd", sprnxy.spr_u201D_)) != null) {
                     this.setSoundMode(TransitionSoundMode.START_SOUND);
                     this.spr_u2122_ = sprhfrxx.spr_u00AE__u253C_/* $VF was: spr®┼ */("loop", "", false);
                     this.spr_u00A7_ = (sprhfrxx = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("snd", sprnxy.spr_u201D_)).spr_u251B__u253B_/* $VF was: spr┛┻ */("name");
                     this.spr_u2018_ = sprhfrxx.spr_u00AE__u253C_/* $VF was: spr®┼ */("builtIn", "", false);
                     String s2;
                     this.spr_u203B_ = s2 = sprhfrxx.spr_u258B__u253B_/* $VF was: spr▋┻ */("embed", sprnxy.spr_u2020_);
                     String s3 = this.spr_u2019_.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(s2).spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
                     spryfz ax;
                     spryfz spryfzx = ax = this.spr_u2019_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.get(s3);
                     ax.spr_u2592__u2590_/* $VF was: spr▒▐ */(this.spr_u2019_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u246B_);
                     spryfzx.spr_u2592__u2590_/* $VF was: spr▒▐ */(this.spr_u2019_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u246B_);
                     byte[] abyte = new byte[spryfzx.spr_u2026_.length];
                     boolean flag = true;
                     this.spr_u00A9_ = abyte;
                     System.arraycopy(ax.spr_u2026_, 0, this.spr_u00A9_, 0, ax.spr_u2026_.length);
                  }
               }
               break;
            case 41:
               this.spr_u00B6_ = new ExtensionList(sprhfrxx);
         }
      }

      if (this.spr_u00B6_ == null && sprhfrx.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         sprhfr sprhfrxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprhfrx.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(0), sprhfr.class);
         this.spr_u2021_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrxx);
      }

      this.spr_u2031_ = sprhfrx.spr_u00AE__u253C_/* $VF was: spr®┼ */("advClick", "", true);
      String s1 = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("spd", "", "fast");
      SlideShowTransition slideshowtransition1;
      switch (spr_u00AE_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s1)) {
         case 42:
            slideshowtransition1 = this;


            this.spr_u2046_ = TransitionSpeed.FAST;
            break;
         case 43:
            slideshowtransition1 = this;
            this.spr_u2046_ = TransitionSpeed.MEDIUM;
            break;
         case 44:
            this.spr_u2046_ = TransitionSpeed.SLOW;
         default:
            slideshowtransition1 = this;
      }

      slideshowtransition1.spr_uFE3B_ = sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("advTm", "", -1);
      if (this.spr_uFE3B_ == -1L) {
         this.spr_uFE3B_ = 0L;
      } else {
         this.spr_u2026_ = true;
      }
   }

   public void setSpeed(TransitionSpeed transitionspeed) {
      this.spr_u2046_ = transitionspeed;
   }

   public TransitionSpeed getSpeed() {
      return this.spr_u2046_;
   }

   public void setDuration(long i) {
      this.spr_u2020_ = i;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = null;
      SlideShowTransition slideshowtransition1;
      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2021_.spr_u201D_, sprnxy.spr_u201D_) && this.spr_u2020_ == 2147483647L) {
         sprhfr.spr_u00AC__u253B_/* $VF was: spr¬┻ */("transition", sprnxy.spr_u201D_);
         sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("transition", sprnxy.spr_u201D_);
         slideshowtransition1 = this;
      } else {
         sprhfr sprhfrxx;
         sprhfrx = (sprhfrxx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("AlternateContent", "http://schemas.openxmlformats.org/markup-compatibility/2006"))
            .spr_u25A1__u253B_/* $VF was: spr□┻ */("Choice", "http://schemas.openxmlformats.org/markup-compatibility/2006");
         if ("http://schemas.microsoft.com/office/powerpoint/2015/09/main".equals(this.spr_u2021_.spr_u201D_)) {
            sprhfrxx = sprhfrxx;
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */(
               sprcep.spr_u2156__u201C_/* $VF was: spr⅖“ */("wycz|.\u007f%:-"), "http://schemas.microsoft.com/office/powerpoint/2015/09/main"
            );
            sprhfrx.spr_u252E__u253B_/* $VF was: spr┮┻ */("Requires", "", sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("#dfl"));
         } else if ("http://schemas.microsoft.com/office/powerpoint/2012/main".equals(this.spr_u2021_.spr_u201D_)) {
            sprhfrxx = sprhfrxx;
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */(sprcep.spr_u2156__u201C_/* $VF was: spr⅖“ */("lbxag5d>!"), "http://schemas.microsoft.com/office/powerpoint/2012/main");
            sprhfrx.spr_u252E__u253B_/* $VF was: spr┮┻ */("Requires", "", "p15");
         } else {
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */(sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("->9=&i%ba"), "http://schemas.microsoft.com/office/powerpoint/2010/main");
            sprhfrx.spr_u252E__u253B_/* $VF was: spr┮┻ */("Requires", "", "p14");
            sprhfrxx = sprhfrxx;
         }

         sprhfr ax;
         (ax = sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("Fallback", "http://schemas.openxmlformats.org/markup-compatibility/2006")
               .spr_u25A1__u253B_/* $VF was: spr□┻ */("transition", sprnxy.spr_u201D_))
            .spr_u25A1__u253B_/* $VF was: spr□┻ */("fade", sprnxy.spr_u201D_);
         ax.spr_u252E__u253B_/* $VF was: spr┮┻ */("spd", "", "slow");
         sprhfrx = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("transition", sprnxy.spr_u201D_);
         sprhfrx.spr_u3027__u253B_/* $VF was: spr〧┻ */("dur", "http://schemas.microsoft.com/office/powerpoint/2010/main", (int)(this.spr_u2020_ & 4294967295L));
         this.spr_u2524__u2538_/* $VF was: spr┤┸ */(ax);
         slideshowtransition1 = this;
      }

      if (slideshowtransition1.spr_u00B6_ != null) {
         this.spr_u00B6_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
         slideshowtransition1 = this;
      } else {
         if (this.spr_u2021_.spr_u2031_ != TransitionType.NONE) {
            this.spr_u2021_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
         }

         slideshowtransition1 = this;
      }

      slideshowtransition1.spr_u2524__u2538_/* $VF was: spr┤┸ */(sprhfrx);
   }

   public Object getOption() {
      if (this.spr_u2021_ == null) {
         return null;
      } else if (this.spr_u2021_ instanceof BlindsSlideTransition) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, BlindsSlideTransition.class).getDirection();
      } else if (this.spr_u2021_ instanceof sprnfr) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, sprnfr.class).spr_u3181__u2506_/* $VF was: sprㆁ┆ */();
      } else if (this.spr_u2021_ instanceof OptionalBlackTransition) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, OptionalBlackTransition.class).getFromBlack();
      } else if (this.spr_u2021_ instanceof SideDirectionTransition) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, SideDirectionTransition.class).getDirection();
      } else if (this.spr_u2021_ instanceof SplitSlideTransition) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, SplitSlideTransition.class).getDirection();
      } else if (this.spr_u2021_ instanceof StripsSlideTransition) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, StripsSlideTransition.class).getDirection();
      } else if (this.spr_u2021_ instanceof ZoomSlideTransition) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, ZoomSlideTransition.class).getDirection();
      } else if (this.spr_u2021_ instanceof GlitterTransition) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, GlitterTransition.class).getDirection();
      } else if (this.spr_u2021_ instanceof LRTransition) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, LRTransition.class).getDirection();
      } else if (this.spr_u2021_ instanceof ShredTransition) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, ShredTransition.class).getDirection();
      } else if (this.spr_u2021_ instanceof FlythroughTransition) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, FlythroughTransition.class).getDirection();
      } else if (this.spr_u2021_ instanceof RevealTransition) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, RevealTransition.class).getDirection();
      } else {
         return this.spr_u2021_ instanceof InvXTransition ? spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2021_, InvXTransition.class).isNotDefaultXDirection() : null;
      }
   }

   public void setAdvanceAfterTime(long i) {
      this.spr_uFE3B_ = i;
   }

   static {
      String[] astring = new String[45];
      boolean flag = true;
      astring[0] = "honeycomb";
      astring[1] = "flash";
      astring[2] = "ripple";
      astring[3] = "pan";
      astring[4] = "vortex";
      astring[5] = "prism";
      astring[6] = "doors";
      astring[7] = "window";
      astring[8] = "warp";
      astring[9] = "glitter";
      astring[10] = "conveyor";
      astring[11] = "flip";
      astring[12] = "switch";
      astring[13] = "gallery";
      astring[14] = "ferris";
      astring[15] = "shred";
      astring[16] = "flythrough";
      astring[17] = "reveal";
      astring[18] = "prstTrans";
      astring[19] = "blinds";
      astring[20] = "checker";
      astring[21] = "circle";
      astring[22] = "comb";
      astring[23] = "cover";
      astring[24] = "cut";
      astring[25] = "diamond";
      astring[26] = "fade";
      astring[27] = "newsflash";
      astring[28] = "plus";
      astring[29] = "push";
      astring[30] = "random";
      astring[31] = "randomBar";
      astring[32] = "split";
      astring[33] = "strips";
      astring[34] = "wedge";
      astring[35] = "wheel";
      astring[36] = "wipe";
      astring[37] = "zoom";
      astring[38] = "dissolve";
      astring[39] = "pull";
      astring[40] = "sndAc";
      astring[41] = "extLst";
      astring[42] = "fast";
      astring[43] = "med";
      astring[44] = "slow";
      spr_u00AE_ = new sprusca(astring);
   }

   public void isAdvanceAfterTime(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2524__u2538_/* $VF was: spr┤┸ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("advClick", "", this.spr_u2031_, true);
      String s = sprhfr.spr_u252E__u253B_/* $VF was: spr┮┻ */("spd", "", "fast");
      SlideShowTransition slideshowtransition1;
      switch (sprqer.spr_u2031_[this.spr_u2046_.ordinal()]) {
         case 1:

            sprhfr.spr_u252E__u253B_/* $VF was: spr┮┻ */("spd", "", "fast");
            slideshowtransition1 = this;
            break;
         case 2:
            sprhfr.spr_u252E__u253B_/* $VF was: spr┮┻ */("spd", "", "med");
            slideshowtransition1 = this;
            break;
         case 3:
            sprhfr.spr_u252E__u253B_/* $VF was: spr┮┻ */("spd", "", "slow");
         default:
            slideshowtransition1 = this;
      }

      if (slideshowtransition1.spr_u2026_) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("advTm", String.valueOf(this.spr_uFE3B_ & 4294967295L));
      }

      sprhfr sprhfrx = null;
      switch (sprqer.spr_u201D_[this.spr_u2022_.ordinal()]) {
         case 1:

            if (this.spr_u00A9_ == null) {
               return;
            } else {
               sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("sndAc", sprnxy.spr_u201D_).spr_u25A1__u253B_/* $VF was: spr□┻ */("stSnd", sprnxy.spr_u201D_);
               sprhfrx.spr_u258B__u253A_/* $VF was: spr▋┺ */("loop", "", this.spr_u2122_, false);
               sprhfrx = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("snd", sprnxy.spr_u201D_);
               if (!this.spr_u201D_) {
                  sprhfrx.spr_u252E__u253B_/* $VF was: spr┮┻ */("embed", sprnxy.spr_u2020_, this.spr_u203B_);
                  sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("name", this.spr_u00A7_);
                  sprhfrx.spr_u258B__u253A_/* $VF was: spr▋┺ */("builtIn", "", this.spr_u2018_, false);
                  return;
               } else {
                  int i = 1;

                  while (true) {
                     String s2 = new StringBuilder()
                        .insert(0, sprcep.spr_u2156__u201C_/* $VF was: spr⅖“ */(" d\u007f` yjpfu uzpf{"))
                        .append(i)
                        .append(sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\"2#"))
                        .toString();
                     if (this.spr_u2019_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.get(s2) == null) {
                        String s1 = s2;
                        String s3 = null;

                        label45: {
                           try {
                              s3 = sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(this.spr_u2019_.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_);
                           } catch (Exception exception) {
                              slideshowtransition1 = this;
                              exception.printStackTrace();
                              break label45;
                           }

                           slideshowtransition1 = this;
                        }

                        spredz a = slideshowtransition1.spr_u2019_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.get(s3)
                           .spr_u2020_
                           .spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/audio", s1);
                        a.spr_u2588__u2590_/* $VF was: spr█▐ */(true);
                        sprhfrx.spr_u252E__u253B_/* $VF was: spr┮┻ */("embed", sprnxy.spr_u2020_, a.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                        spryfz ax = new spryfz(s1, this.spr_u00A9_);
                        ax.spr_u201C_ = "audio/wav";
                        this.spr_u2019_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2586__u2591_/* $VF was: spr▆░ */(ax);
                        return;
                     }

                     i++;
                  }
               }
            }
         case 2:
            sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("sndAc", sprnxy.spr_u201D_).spr_u25A1__u253B_/* $VF was: spr□┻ */("endSnd", sprnxy.spr_u201D_);
            return;
      }
   }

   public SlideShowTransition(ActiveSlide activeslide) {
      this.spr_u2046_ = TransitionSpeed.FAST;
      this.spr_u2020_ = 2147483647L;
      this.spr_uFE3B_ = 0L;
      this.spr_u2026_ = false;
      this.spr_u2018_ = false;
      this.spr_u2122_ = false;
      this.spr_u203B_ = "";
      this.spr_u2022_ = TransitionSoundMode.NONE;
      this.spr_u201D_ = false;
      this.spr_u2019_ = activeslide;
   }

   public void setAdvanceOnClick(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public Transition getValue() {
      return this.spr_u2021_;
   }

   public void setBuiltInSound(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public boolean isAdvanceAfterTime() {
      return this.spr_u2026_;
   }
}
