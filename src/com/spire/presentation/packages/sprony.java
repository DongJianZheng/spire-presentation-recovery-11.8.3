package com.spire.presentation.packages;

@sprtea
public class sprony {
   private static final sprusca spr_u2031_;

   public static long spr_u2046__u258D_/* $VF was: spr⁆▍ */(String s, spryvx spryvx) {
      long a = spruwga.spr_u222B__u21A1__uFEFF__u2014_/* $VF was: spr∫↡﻿— */(s) & 4294967295L;
      if (!spryvx.spr_u2018__u2585_/* $VF was: spr‘▅ */().spr_u215F__u00AC_/* $VF was: spr⅟¬ */(a)) {
         throw new IllegalStateException();
      } else {
         return (Long)spryvx.spr_u2018__u2585_/* $VF was: spr‘▅ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(a);
      }
   }

   public static void spr_u2536__u258D_/* $VF was: spr┶▍ */(sprvet sprvet, sprphy sprphy, spryvx spryvx) {
      if (sprvet != null) {
         sprncy sprncy = new sprncy();
         sprphy.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprncy);
         spr_u258E__u258C_/* $VF was: spr▎▌ */(sprvet, sprncy, spryvx);
      }
   }

   public static void spr_u2023__u258D_/* $VF was: spr‣▍ */(sprvet sprvet, sprvyx sprvyx, spryvx spryvx) {
      if (sprvet != null) {
         sprncy sprncy = new sprncy();
         sprvyx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprncy);
         spr_u258E__u258C_/* $VF was: spr▎▌ */(sprvet, sprncy, spryvx);
      }
   }

   public static void spr_u2557__u258C_/* $VF was: spr╗▌ */(sprvet sprvet, sprtxx sprtxx, spryvx spryvx) {
      if (sprvet != null) {
         sprncy sprncy = new sprncy();
         sprtxx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprncy);
         spr_u258E__u258C_/* $VF was: spr▎▌ */(sprvet, sprncy, spryvx);
      }
   }

   static {
      String[] astring = new String[7];
      boolean flag = true;
      astring[0] = "sldTgt";
      astring[1] = "sndTgt";
      astring[2] = "spTgt";
      astring[3] = "bg";
      astring[4] = "txEl";
      astring[5] = "charRg";
      astring[6] = "pRg";
      spr_u2031_ = new sprusca(astring);
   }

   private static boolean spr_u222D__u258D_(String xmlSpid, spryvx timelineSerializationContext) {
      if (xmlSpid == null) {
         return false;
      }
      long id = spruwga.spr_u222B__u21A1__uFEFF__u2014_(xmlSpid) & 0xFFFFFFFFL;
      return timelineSerializationContext.spr_u2018__u2585_().spr_u215F__u00AC_((Object)id);
   }

   private static void spr_u25CF__u258D_(sprsct shapeTargetElementData, sprncy clientVisualElementContainer, spryvx timelineSerializationContext) {
      if (shapeTargetElementData == null) {
         throw new IllegalStateException();
      }
      if (clientVisualElementContainer == null) {
         throw new IllegalStateException();
      }
      if (shapeTargetElementData.spr_u201C__u2554_() == null) {
         String spid = shapeTargetElementData.spr_u25CD__u2555_();
         if (!spr_u222D__u258D_(spid, timelineSerializationContext)) {
            return;
         }
         sprxox target = new sprxox();
         clientVisualElementContainer.spr_u251F__u2556_().add(target);
         target.spr_u224B__u2585_(0);
         target.spr_u250E__u2556_(spr_u2046__u258D_(shapeTargetElementData.spr_u25CD__u2555_(), timelineSerializationContext));
         target.spr_u251A__u2556_(-1);
         target.spr_u2592__u2557_(-1);
         return;
      }
      switch (spr_u2031_.spr_u2327__u2157_(shapeTargetElementData.spr_u201C__u2554_().spr_u232D__uFEFF__u2014_())) {
         case 3: {
            sprxox target = new sprxox();
            clientVisualElementContainer.spr_u251F__u2556_().add(target);
            target.spr_u224B__u2585_(6);
            target.spr_u250E__u2556_(spr_u2046__u258D_(shapeTargetElementData.spr_u25CD__u2555_(), timelineSerializationContext));
            return;
         }
         case 4: {
            sprsft soundTarget = (sprsft)shapeTargetElementData.spr_u201C__u2554_().spr_u2514__u2022_();
            sprgvx sound = soundTarget.spr_u2121__u250A_();
            if (sound == null) {
               return;
            }
            switch (spr_u2031_.spr_u2327__u2157_(sound.spr_u232D__uFEFF__u2014_())) {
               case 5: {
                  sprbau timing = (sprbau)sound.spr_u2514__u2022_();
                  sprxox target = new sprxox();
                  clientVisualElementContainer.spr_u251F__u2556_().add(target);
                  target.spr_u224B__u2585_(2);
                  target.spr_u251A__u2556_((int)(timing.spr_u2503__u254B_() & 0xFFFFFFFFL));
                  target.spr_u2592__u2557_((int)(timing.spr_u2503__uFE34_() & 0xFFFFFFFFL));
                  target.spr_u250E__u2556_(spr_u2046__u258D_(shapeTargetElementData.spr_u25CD__u2555_(), timelineSerializationContext));
                  return;
               }
               default:
                  return;
            }
         }
         default:
            return;
      }
   }

   private static void spr_u258E__u258C_(sprvet timeTargetElementData, sprncy clientVisualElementContainer, spryvx timelineSerializationContext) {
      if (timeTargetElementData == null || timeTargetElementData.spr_u2504__u21C7_() == null) {
         throw new IllegalStateException();
      }
      if (clientVisualElementContainer == null) {
         throw new IllegalStateException();
      }
      sprgvx target = timeTargetElementData.spr_u2504__u21C7_();
      switch (spr_u2031_.spr_u2327__u2157_(target.spr_u232D__uFEFF__u2014_())) {
         case 0: {
            sprbux targetElement = new sprbux();
            clientVisualElementContainer.spr_u251F__u2556_().add(targetElement);
            return;
         }
         case 1: {
            sprwpx behavior = new sprwpx();
            clientVisualElementContainer.spr_u251F__u2556_().add(behavior);
            sprixw timing = (sprixw)target.spr_u2514__u2022_();
            behavior.spr_u224B__u2585_(3);
            long duration = 0L;
            boolean parsed = true;
            try {
               duration = Long.parseLong(timing.spr_u203C__u2580_());
            } catch (NumberFormatException ex) {
               parsed = false;
            }
            if (parsed) {
               behavior.spr_u258F__u2584_(duration);
               return;
            }
            throw new IllegalStateException();
         }
         case 2: {
            sprsct shapeTarget = (sprsct)target.spr_u2514__u2022_();
            spr_u25CF__u258D_(shapeTarget, clientVisualElementContainer, timelineSerializationContext);
            return;
         }
         default:
            return;
      }
   }
}
