package com.spire.presentation.packages;

import com.spire.presentation.AudioVolumeType;
import com.spire.presentation.IShape;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeCollection;
import com.spire.presentation.collections.AnimationEffectCollection;
import com.spire.presentation.drawing.animation.AnimationEffect;
import com.spire.presentation.drawing.animation.TextAnimation;
import com.spire.presentation.drawing.animation.TimeLine;
import java.util.Iterator;

@sprtea
public class sprely {
   private static sprvrx spr_u2031_ = new sprvrx();

   public static sprset spr_u251A__u2585_/* $VF was: spr┚▅ */(sprgvx sprgvx) {
      if (!spr_u2522__u2585_/* $VF was: spr┢▅ */(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         String s = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("T*W.^\u0004X!_(NkA{GkS8\u001a%U?\u001a*V'U<_/");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
         throw new IllegalArgumentException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      } else if ("par".equals(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         sprtjt sprtjt;
         spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((sprtjt = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgvx.spr_u2514__u2022_/* $VF was: spr└• */(), sprtjt.class)) != null);
         return sprtjt.spr_u2541__u2555_/* $VF was: spr╁╕ */();
      } else if ("seq".equals(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         sprsat sprsat;
         spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((sprsat = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgvx.spr_u2514__u2022_/* $VF was: spr└• */(), sprsat.class)) != null);
         return sprsat.spr_u2541__u2555_/* $VF was: spr╁╕ */();
      } else if ("excl".equals(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         sprbgt sprbgt;
         spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((sprbgt = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgvx.spr_u2514__u2022_/* $VF was: spr└• */(), sprbgt.class)) != null);
         return sprbgt.spr_u2541__u2555_/* $VF was: spr╁╕ */();
      } else if ("audio".equals(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         sprdgt sprdgt;
         spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((sprdgt = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgvx.spr_u2514__u2022_/* $VF was: spr└• */(), sprdgt.class)) != null);
         return sprdgt.spr_u252A__u2553_/* $VF was: spr┪╓ */().spr_u2541__u2555_/* $VF was: spr╁╕ */();
      } else if ("video".equals(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         sprlkt a;
         spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgvx.spr_u2514__u2022_/* $VF was: spr└• */(), sprlkt.class)) != null);
         return a.spr_u252A__u2553_/* $VF was: spr┪╓ */().spr_u2541__u2555_/* $VF was: spr╁╕ */();
      } else {
         throw new IllegalStateException(sprvtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("y&W$U'n W,t&^,j(H,T=\u001a T*U'I I=_'Y0"));
      }
   }

   @sprtea
   public static float spr_u2536__u2585_/* $VF was: spr┶▅ */(String s) {
      if (s == null) {
         return Float.NaN;
      } else {
         return "indefinite".equals(s) ? Float.POSITIVE_INFINITY : (float)spruwga.spr_u25A9__u06E9__uFEFF__u2014_/* $VF was: spr▩۩﻿— */(s) / 1000.0F;
      }
   }

   @sprtea
   public static String spr_u2591__u2539_/* $VF was: spr░┹ */(float f) {
      return Float.isInfinite(f) && f > 0.0F ? "indefinite" : spruwga.spr_u2583__u2515_/* $VF was: spr▃┕ */((long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 1000.0F));
   }

   @sprtea
   public static void spr_u2513__u2585_/* $VF was: spr┓▅ */(sprgvx sprgvx, long[] along) {
      if (spr_u2522__u2585_/* $VF was: spr┢▅ */(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         sprset sprset = spr_u251A__u2585_/* $VF was: spr┚▅ */(sprgvx);
         along[0] = sprset.spr_u2539__u2018_/* $VF was: spr┹‘ */();
         if (sprset.spr_u2523__u2554_/* $VF was: spr┣╔ */() != null && sprset.spr_u2523__u2554_/* $VF was: spr┣╔ */().spr_u250A__u2555_/* $VF was: spr┊╕ */() != null) {
            sprgvx[] a;
            int i = (a = sprset.spr_u2523__u2554_/* $VF was: spr┣╔ */().spr_u250A__u2555_/* $VF was: spr┊╕ */()).length;

            int ax;
            for (int k = ax = 0; k < i; k = ax) {
               spr_u2513__u2585_/* $VF was: spr┓▅ */(a[ax++], along);
            }
         }
      }
   }

   public static boolean spr_u2522__u2585_/* $VF was: spr┢▅ */(String s) {
      return spr_u2031_.contains(s);
   }

   @sprtea
   public static void spr_u250E__u2584_/* $VF was: spr┎▄ */(sprumt sprumt, sprsuja sprsuja) {
      spraft a = sprumt.spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */();
      a.spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      a.spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_());
   }

   @sprtea
   public static String spr_u2588__u2584_/* $VF was: spr█▄ */(IShape ishape) {
      return spruwga.spr_u2583__u2515_/* $VF was: spr▃┕ */(((Shape)ishape).spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u2120__u253E_/* $VF was: spr℠┾ */());
   }

   @sprtea
   public static sprybt spr_u25A4__u2584_/* $VF was: spr▤▄ */(sprgvx sprgvx) {
      sprybt sprybt = null;
      sprvzs a;
      if ((a = sprgvx.spr_u2514__u2022_/* $VF was: spr└• */()) instanceof sprqmt) {
         return ((sprqmt)a).spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      }

      if (a instanceof sprxjt) {
         return ((sprxjt)a).spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      }

      if (a instanceof sprppt) {
         return ((sprppt)a).spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      }

      if (a instanceof sprqtt) {
         return ((sprqtt)a).spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      }

      if (a instanceof sprist) {
         return ((sprist)a).spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      }

      if (a instanceof spruot) {
         return ((spruot)a).spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      }

      if (a instanceof spript) {
         return ((spript)a).spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      }

      if (a instanceof sprqdt) {
         sprybt = ((sprqdt)a).spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      }

      return sprybt;
   }

   @sprtea
   public static float spr_u322E__u20DE__u258E_/* $VF was: spr㈮⃞▎ */(int i) {
      if (i == AudioVolumeType.LOUD.getValue()) {
         return 0.8F;
      } else if (i == AudioVolumeType.MEDIUM.getValue()) {
         return 0.5F;
      } else {
         return i == AudioVolumeType.LOW.getValue() ? 0.2F : 0.0F;
      }
   }

   @sprtea
   public static long spr_u2511__u2585_/* $VF was: spr┑▅ */(sprnwba sprnwba) {
      long i = 0L;
      sprgst a;
      if ((a = sprnwba.spr_u2042__u2154_/* $VF was: spr⁂⅔ */().spr_u2587__u2541_/* $VF was: spr▇╁ */()) != null
         && a.spr_u21C6__u2555_/* $VF was: spr⇆╕ */() != null
         && a.spr_u21C6__u2555_/* $VF was: spr⇆╕ */().spr_u250A__u2555_/* $VF was: spr┊╕ */() != null) {
         sprgvx[] ax;
         int j = (ax = a.spr_u21C6__u2555_/* $VF was: spr⇆╕ */().spr_u250A__u2555_/* $VF was: spr┊╕ */()).length;

         int axx;
         for (int l = axx = 0; l < j; l = axx) {
            sprgvx sprgvx = ax[axx];
            long[] along1 = new long[1];
            boolean flag = true;
            along1[0] = i;
            long[] axxx = along1;
            spr_u2513__u2585_/* $VF was: spr┓▅ */(sprgvx, axxx);
            axx++;
            i = axxx[0];
         }

         return i;
      } else {
         return i;
      }
   }

   @sprtea
   public static void spr_u2505__u2585_/* $VF was: spr┅▅ */(sprzwba sprzwba, sprjht sprjht, spryvx spryvx) throws Exception {
      if (sprzwba == null) {
         throw new NullPointerException(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("I'S/_\u001dS/_$"));
      }

      if (spryvx.spr_u2534__u2584_/* $VF was: spr┴▄ */().spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprzwba)) {
         sprlkt sprlkt = (sprlkt)sprjht.spr_u203B__u2554_/* $VF was: spr※╔ */().spr_u25A7__u2506_/* $VF was: spr▧┆ */("video").spr_u2514__u2022_/* $VF was: spr└• */();
         sprlkt.spr_u252A__u2553_/* $VF was: spr┪╓ */().spr_u2593__u2553_/* $VF was: spr▓╓ */(spr_u322E__u20DE__u258E_/* $VF was: spr㈮⃞▎ */(sprzwba.getVolume().getValue()) * 100.0F);
         spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
               sprlkt.spr_u252A__u2553_/* $VF was: spr┪╓ */()
                  .spr_u2579__u2554_/* $VF was: spr╹╔ */()
                  .spr_u2527__u2555_/* $VF was: spr┧╕ */()
                  .spr_u25A7__u2506_/* $VF was: spr▧┆ */("spTgt")
                  .spr_u2514__u2022_/* $VF was: spr└• */(),
               sprsct.class
            )
            .spr_u2580__u2555_/* $VF was: spr▀╕ */(spruwga.spr_u2583__u2515_/* $VF was: spr▃┕ */((Long)spryvx.spr_u2534__u2584_/* $VF was: spr┴▄ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(sprzwba)));
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u2524__u2585_(com.spire.presentation.drawing.animation.TimeLine arg0, com.spire.presentation.ShapeCollection arg1, com.spire.presentation.packages.sprgst arg2, com.spire.presentation.packages.spryvx arg3) throws java.lang.Exception {
      if (!(arg2 != null)) {
         java.lang.IllegalStateException recoveredValue1 = new java.lang.IllegalStateException();
         throw recoveredValue1;
      }
      int recoveredValue2 = 0;
      com.spire.presentation.drawing.animation.SequenceCollection recoveredValue3 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getInteractiveSequences();
      int recoveredValue4 = ((com.spire.presentation.drawing.animation.SequenceCollection)(recoveredValue3)).getCount();
      joinrecoveredValue5: {
if (recoveredValue4 != 0) {
         
         break joinrecoveredValue5;
      } else {
         com.spire.presentation.collections.AnimationEffectCollection recoveredValue7 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getMainSequence();
         int recoveredValue8 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue7)).getCount();
         if (!(recoveredValue8 != 0)) {
            return;
         }
         
         break joinrecoveredValue5;
      }
      }
      com.spire.presentation.packages.sprdbt recoveredValue10 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2026__u2550_();
      com.spire.presentation.packages.sprjht recoveredValue11 = ((com.spire.presentation.packages.sprdbt)(recoveredValue10)).spr_u322F__u20E0__u00AE_();
      com.spire.presentation.packages.sprrxs recoveredValue12 = ((com.spire.presentation.packages.sprjht)(recoveredValue11)).spr_u203B__u2554_();
      java.lang.String recoveredValue13 = "par";
      com.spire.presentation.packages.sprgvx recoveredValue14 = ((com.spire.presentation.packages.sprrxs)(recoveredValue12)).spr_u25A7__u2506_((java.lang.String)(recoveredValue13));
      com.spire.presentation.packages.sprvzs recoveredValue15 = ((com.spire.presentation.packages.sprgvx)(recoveredValue14)).spr_u2514__u2022_();
      com.spire.presentation.packages.sprtjt recoveredValue16 = (com.spire.presentation.packages.sprtjt)((java.lang.Object)(recoveredValue15));
      com.spire.presentation.packages.sprtjt recoveredValue17 = recoveredValue16;
      com.spire.presentation.packages.sprset recoveredValue18 = ((com.spire.presentation.packages.sprtjt)(recoveredValue17)).spr_u2541__u2555_();
      int recoveredValue19 = recoveredValue2 + (1);
      com.spire.presentation.packages.sprtfr recoveredValue20 = com.spire.presentation.packages.sprtfr.spr_u203C_;
      ((com.spire.presentation.packages.sprset)(recoveredValue18)).spr_u2535__u2553_((com.spire.presentation.packages.sprtfr)(recoveredValue20));
      com.spire.presentation.packages.sprset recoveredValue21 = ((com.spire.presentation.packages.sprtjt)(recoveredValue17)).spr_u2541__u2555_();
      ((com.spire.presentation.packages.sprset)(recoveredValue21)).spr_u2583__u2554_((int)(recoveredValue19));
      com.spire.presentation.packages.sprset recoveredValue22 = ((com.spire.presentation.packages.sprtjt)(recoveredValue17)).spr_u2541__u2555_();
      com.spire.presentation.packages.sprler recoveredValue23 = com.spire.presentation.packages.sprler.spr_u201D_;
      ((com.spire.presentation.packages.sprset)(recoveredValue22)).spr_u253C__u2543_((com.spire.presentation.packages.sprler)(recoveredValue23));
      com.spire.presentation.packages.sprset recoveredValue24 = ((com.spire.presentation.packages.sprtjt)(recoveredValue17)).spr_u2541__u2555_();
      java.lang.String recoveredValue25 = com.spire.presentation.packages.sprely.spr_u2591__u2539_((float)(java.lang.Float.intBitsToFloat(2139095040)));
      ((com.spire.presentation.packages.sprset)(recoveredValue24)).spr_u2521__u2554_((java.lang.String)(recoveredValue25));
      com.spire.presentation.packages.sprset recoveredValue26 = ((com.spire.presentation.packages.sprtjt)(recoveredValue17)).spr_u2541__u2555_();
      com.spire.presentation.packages.sprgwq recoveredValue27 = com.spire.presentation.packages.sprgwq.spr_u2026_;
      ((com.spire.presentation.packages.sprset)(recoveredValue26)).spr_u257F__u2553_((com.spire.presentation.packages.sprgwq)(recoveredValue27));
      com.spire.presentation.drawing.animation.SequenceCollection recoveredValue28 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getInteractiveSequences();
      int recoveredValue29 = ((com.spire.presentation.drawing.animation.SequenceCollection)(recoveredValue28)).getCount();
      joinrecoveredValue30: {
if (recoveredValue29 != 0) {
         
         break joinrecoveredValue30;
      } else {
         com.spire.presentation.collections.AnimationEffectCollection recoveredValue32 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getMainSequence();
         int recoveredValue33 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue32)).getCount();
         if (!(recoveredValue33 != 0)) {
            return;
         }
         
         break joinrecoveredValue30;
      }
      }
      com.spire.presentation.packages.sprset recoveredValue35 = ((com.spire.presentation.packages.sprtjt)(recoveredValue17)).spr_u2541__u2555_();
      com.spire.presentation.packages.sprdbt recoveredValue36 = ((com.spire.presentation.packages.sprset)(recoveredValue35)).spr_u2018__u2553_();
      com.spire.presentation.packages.sprjht recoveredValue37 = ((com.spire.presentation.packages.sprdbt)(recoveredValue36)).spr_u322F__u20E0__u00AE_();
      com.spire.presentation.packages.sprjht recoveredValue38 = recoveredValue37;
      com.spire.presentation.collections.AnimationEffectCollection recoveredValue39 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getMainSequence();
      int recoveredValue40 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue39)).getCount();
      int recoveredValue49;
      joinrecoveredValue41: {
if (recoveredValue40 <= 0) {
         recoveredValue49 = (int)(recoveredValue19);
         break joinrecoveredValue41;
      } else {
         int[] recoveredValue43 = new int[1];
         recoveredValue43[0] = recoveredValue19;
         int[] recoveredValue44 = recoveredValue43;
         com.spire.presentation.collections.AnimationEffectCollection recoveredValue45 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getMainSequence();
         com.spire.presentation.packages.sprxlx.spr_u2591__u2584_((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue45), (int[])(recoveredValue44), (com.spire.presentation.packages.sprjht)(recoveredValue38), (com.spire.presentation.packages.spryvx)(arg3));
         int recoveredValue46 = recoveredValue44[0];
         int recoveredValue47 = recoveredValue46;
         recoveredValue49 = (int)(recoveredValue47);
         break joinrecoveredValue41;
      }
      }
      com.spire.presentation.drawing.animation.SequenceCollection recoveredValue50 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getInteractiveSequences();
      java.util.Iterator recoveredValue51 = ((java.lang.Iterable)(recoveredValue50)).iterator();
      java.util.Iterator recoveredValue52 = recoveredValue51;
      int recoveredValue54 = (int)(recoveredValue49);
      java.util.Iterator recoveredValue55 = (java.util.Iterator)(recoveredValue51);
      int recoveredValue68;
      loopExitrecoveredValue53: {
looprecoveredValue56: while (true) {
         boolean recoveredValue57 = ((java.util.Iterator)(recoveredValue55)).hasNext();
         if ((recoveredValue57 ? 1 : 0) == 0) {
            recoveredValue68 = (int)(recoveredValue54);
            break loopExitrecoveredValue53;
         } else {
            java.lang.Object recoveredValue59 = ((java.util.Iterator)(recoveredValue52)).next();
            com.spire.presentation.collections.AnimationEffectCollection recoveredValue60 = (com.spire.presentation.collections.AnimationEffectCollection)((java.lang.Object)(recoveredValue59));
            com.spire.presentation.collections.AnimationEffectCollection recoveredValue61 = recoveredValue60;
            int[] recoveredValue62 = new int[1];
            recoveredValue62[0] = recoveredValue54;
            int[] recoveredValue63 = recoveredValue62;
            com.spire.presentation.packages.sprxlx.spr_u2591__u2584_((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue61), (int[])(recoveredValue63), (com.spire.presentation.packages.sprjht)(recoveredValue38), (com.spire.presentation.packages.spryvx)(arg3));
            int recoveredValue64 = recoveredValue63[0];
            int recoveredValue65 = recoveredValue64;
            int recoveredValue66 = (int)(recoveredValue65);
            java.util.Iterator recoveredValue67 = (java.util.Iterator)(recoveredValue52);
            recoveredValue54 = recoveredValue66;
            recoveredValue55 = recoveredValue67;
            continue looprecoveredValue56;
         }
      }
      }
      com.spire.presentation.packages.sprzru recoveredValue69 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
      com.spire.presentation.packages.sprzru recoveredValue70 = recoveredValue69;
      com.spire.presentation.packages.sprgpt recoveredValue71 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u00AC__u2551_();
      ((com.spire.presentation.packages.sprgpt)(recoveredValue71)).spr_u2023__u2551_((com.spire.presentation.packages.sprzru)(null));
      com.spire.presentation.packages.sprdtt recoveredValue72 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2242__u2551_();
      com.spire.presentation.packages.sprzru recoveredValue73 = ((com.spire.presentation.packages.sprdtt)(recoveredValue72)).spr_u322F__u20E0__u00AE_();
      if (recoveredValue70 == null) {
         int recoveredValue74 = 0;
         com.spire.presentation.collections.TextAnimationCollection recoveredValue75 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getTextAnimations();
         java.util.Iterator recoveredValue76 = ((java.lang.Iterable)(recoveredValue75)).iterator();
         java.util.Iterator recoveredValue77 = recoveredValue76;
         int recoveredValue79 = (int)(recoveredValue74);
         java.util.Iterator recoveredValue80 = (java.util.Iterator)(recoveredValue76);
         int recoveredValue440;
         loopExitrecoveredValue78: {
   looprecoveredValue81: while (true) {
            boolean recoveredValue82 = ((java.util.Iterator)(recoveredValue80)).hasNext();
            if ((recoveredValue82 ? 1 : 0) == 0) {
               recoveredValue440 = (int)(recoveredValue79);
               break loopExitrecoveredValue78;
            } else {
               java.lang.Object recoveredValue84 = ((java.util.Iterator)(recoveredValue77)).next();
               com.spire.presentation.drawing.animation.TextAnimation recoveredValue85 = (com.spire.presentation.drawing.animation.TextAnimation)((java.lang.Object)(recoveredValue84));
               com.spire.presentation.drawing.animation.TextAnimation recoveredValue86 = recoveredValue85;
               int recoveredValue87 = 0;
               com.spire.presentation.packages.sprybs recoveredValue88 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
               com.spire.presentation.packages.sprwvn recoveredValue89 = ((com.spire.presentation.packages.sprybs)(recoveredValue88)).spr_u253D__u2542_();
               java.util.Iterator recoveredValue90 = ((java.lang.Iterable)(recoveredValue89)).iterator();
               java.util.Iterator recoveredValue91 = recoveredValue90;
               int recoveredValue92 = (int)(recoveredValue87);
               looprecoveredValue93: while (true) {
                  boolean recoveredValue94 = ((java.util.Iterator)(recoveredValue91)).hasNext();
                  if ((recoveredValue94 ? 1 : 0) == 0) {
                     if (recoveredValue92 == 0) {
                        com.spire.presentation.packages.sprely.spr_u2586__u2584_((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86), (int)(recoveredValue79));
                        boolean recoveredValue95 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u2026_;
                        if ((recoveredValue95 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprzru recoveredValue96 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                           if (!(recoveredValue96 != null)) {
                              com.spire.presentation.packages.sprecr recoveredValue100 = new com.spire.presentation.packages.sprecr((java.lang.String)((com.spire.presentation.packages.sprvtb.spr_u2156__u201C_((java.lang.String)(("\u007f;H&HiS'\u001a+O V-\u001a%S:Ng"))))));
                              throw recoveredValue100;
                           }
                           com.spire.presentation.packages.sprzru recoveredValue101 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                           com.spire.presentation.packages.sprrxs recoveredValue102 = ((com.spire.presentation.packages.sprzru)(recoveredValue101)).spr_u2528__u2578_();
                           java.lang.String recoveredValue103 = "bldP";
                           com.spire.presentation.packages.sprgvx recoveredValue104 = ((com.spire.presentation.packages.sprrxs)(recoveredValue102)).spr_u25A7__u2506_((java.lang.String)(recoveredValue103));
                           com.spire.presentation.packages.sprvzs recoveredValue105 = ((com.spire.presentation.packages.sprgvx)(recoveredValue104)).spr_u2514__u2022_();
                           com.spire.presentation.packages.sprept recoveredValue106 = (com.spire.presentation.packages.sprept)((java.lang.Object)(recoveredValue105));
                           com.spire.presentation.packages.sprept recoveredValue107 = recoveredValue106;
                           com.spire.presentation.packages.sprybs recoveredValue108 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                           com.spire.presentation.IShape recoveredValue109 = ((com.spire.presentation.packages.sprybs)(recoveredValue108)).spr_u2544__u253A_();
                           joinrecoveredValue110: {
                     if (recoveredValue109 == null) {
                              
                              break joinrecoveredValue110;
                           } else {
                              com.spire.presentation.packages.sprybs recoveredValue112 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                              com.spire.presentation.IShape recoveredValue113 = ((com.spire.presentation.packages.sprybs)(recoveredValue112)).spr_u2544__u253A_();
                              java.lang.String recoveredValue114 = com.spire.presentation.packages.sprely.spr_u2588__u2584_((com.spire.presentation.IShape)(recoveredValue113));
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2580__u2555_((java.lang.String)(recoveredValue114));
                              
                              break joinrecoveredValue110;
                           }
                           }
                           long recoveredValue116 = (long)(recoveredValue79);
                           ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2019__u2554_((long)(recoveredValue116));
                           com.spire.presentation.packages.sprybs recoveredValue117 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                           com.spire.presentation.packages.sprwvn recoveredValue118 = ((com.spire.presentation.packages.sprybs)(recoveredValue117)).spr_u253D__u2542_();
                           int recoveredValue119 = ((com.spire.presentation.packages.sprwvn)(recoveredValue118)).size();
                           int recoveredValue123;
                           joinrecoveredValue120: {
                     if (recoveredValue119 <= 1) {
                              recoveredValue123 = (int)(0);
                              break joinrecoveredValue120;
                           } else {
                              recoveredValue123 = (int)(1);
                              break joinrecoveredValue120;
                           }
                           }
                           ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2587__u2555_((boolean)(((recoveredValue123 & 1) != 0)));
                           com.spire.presentation.packages.sprybs recoveredValue124 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                           int recoveredValue125 = ((com.spire.presentation.packages.sprybs)(recoveredValue124)).spr_u2526__u2542_();
                           java.lang.String recoveredValue133;
                           joinrecoveredValue126: {
                     if (recoveredValue125 != -2147483648) {
                              com.spire.presentation.packages.sprybs recoveredValue127 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                              int recoveredValue128 = ((com.spire.presentation.packages.sprybs)(recoveredValue127)).spr_u2526__u2542_();
                              java.lang.String recoveredValue129 = java.lang.Integer.toString((int)(recoveredValue128));
                              recoveredValue133 = (java.lang.String)(recoveredValue129);
                              break joinrecoveredValue126;
                           } else {
                              java.lang.String recoveredValue131 = "indefinite";
                              recoveredValue133 = (java.lang.String)(recoveredValue131);
                              break joinrecoveredValue126;
                           }
                           }
                           ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u322E__u20DE__u2554_((java.lang.String)(recoveredValue133));
                           com.spire.presentation.packages.sprybs recoveredValue134 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                           boolean recoveredValue135 = ((com.spire.presentation.packages.sprybs)(recoveredValue134)).spr_u233A__u2542_();
                           ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2591__u2553_((boolean)(recoveredValue135));
                           com.spire.presentation.packages.sprfrs recoveredValue136 = com.spire.presentation.packages.sprfrs.spr_u201D_;
                           int recoveredValue137 = ((com.spire.presentation.packages.sprfrs)(recoveredValue136)).spr_u2540_();
                           int recoveredValue138 = recoveredValue137;
                           int[] recoveredValue139 = com.spire.presentation.packages.sprzky.spr_u2031_;
                           com.spire.presentation.drawing.animation.ParagraphBuildType recoveredValue140 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).getParagraphBuildType();
                           int recoveredValue141 = ((com.spire.presentation.drawing.animation.ParagraphBuildType)(recoveredValue140)).ordinal();
                           int recoveredValue142 = recoveredValue139[recoveredValue141];
                           switch ((int)(recoveredValue142)) {
                              case 1: {
                              com.spire.presentation.packages.sprfrs recoveredValue143 = com.spire.presentation.packages.sprfrs.spr_u00B6_;
                              int recoveredValue144 = (int)(recoveredValue138);
                              com.spire.presentation.packages.sprfrs recoveredValue145 = (com.spire.presentation.packages.sprfrs)(recoveredValue143);
                              looprecoveredValue146: while (true) {
                                 if (0 != 0) {
                                    int recoveredValue147 = (int)(recoveredValue144);
                                    com.spire.presentation.packages.sprfrs recoveredValue148 = (com.spire.presentation.packages.sprfrs)(recoveredValue145);
                                    recoveredValue144 = recoveredValue147;
                                    recoveredValue145 = recoveredValue148;
                                    continue looprecoveredValue146;
                                 } else {
                                    int recoveredValue149 = ((com.spire.presentation.packages.sprfrs)(recoveredValue145)).spr_u2540_();
                                    int recoveredValue150 = recoveredValue149;
                                    com.spire.presentation.packages.sprfrs recoveredValue151 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue150));
                                    ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue151));
                                    com.spire.presentation.packages.sprybs recoveredValue152 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                                    com.spire.presentation.drawing.animation.AnimationEffect recoveredValue153 = ((com.spire.presentation.packages.sprybs)(recoveredValue152)).spr_u2509__u2542_();
                                    int recoveredValue157;
                                    joinrecoveredValue154: {
                              if (recoveredValue153 == null) {
                                       recoveredValue157 = (int)(0);
                                       break joinrecoveredValue154;
                                    } else {
                                       recoveredValue157 = (int)(1);
                                       break joinrecoveredValue154;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u25A5__u2554_((boolean)(((recoveredValue157 & 1) != 0)));
                                    int recoveredValue158 = recoveredValue79 + (1);
                                    int recoveredValue159 = (int)(recoveredValue158);
                                    java.util.Iterator recoveredValue160 = (java.util.Iterator)(recoveredValue77);
                                    recoveredValue79 = recoveredValue159;
                                    recoveredValue80 = recoveredValue160;
                                    continue looprecoveredValue81;
                                 }
                              }
                              }
                              case 2: {
                              com.spire.presentation.packages.sprfrs recoveredValue161 = com.spire.presentation.packages.sprfrs.spr_u2026_;
                              int recoveredValue162 = ((com.spire.presentation.packages.sprfrs)(recoveredValue161)).spr_u2540_();
                              int recoveredValue163 = recoveredValue162;
                              com.spire.presentation.packages.sprfrs recoveredValue164 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue163));
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue164));
                              com.spire.presentation.packages.sprybs recoveredValue165 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                              com.spire.presentation.drawing.animation.AnimationEffect recoveredValue166 = ((com.spire.presentation.packages.sprybs)(recoveredValue165)).spr_u2509__u2542_();
                              int recoveredValue170;
                              joinrecoveredValue167: {
                        if (recoveredValue166 == null) {
                                 recoveredValue170 = (int)(0);
                                 break joinrecoveredValue167;
                              } else {
                                 recoveredValue170 = (int)(1);
                                 break joinrecoveredValue167;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u25A5__u2554_((boolean)(((recoveredValue170 & 1) != 0)));
                              int recoveredValue171 = recoveredValue79 + (1);
                              int recoveredValue172 = (int)(recoveredValue171);
                              java.util.Iterator recoveredValue173 = (java.util.Iterator)(recoveredValue77);
                              recoveredValue79 = recoveredValue172;
                              recoveredValue80 = recoveredValue173;
                              continue looprecoveredValue81;
                              }
                              case 3: {
                              com.spire.presentation.packages.sprfrs recoveredValue174 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                              int recoveredValue175 = ((com.spire.presentation.packages.sprfrs)(recoveredValue174)).spr_u2540_();
                              int recoveredValue176 = recoveredValue175;
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2588__u2553_((long)(1L));
                              com.spire.presentation.packages.sprfrs recoveredValue177 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue176));
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue177));
                              com.spire.presentation.packages.sprybs recoveredValue178 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                              com.spire.presentation.drawing.animation.AnimationEffect recoveredValue179 = ((com.spire.presentation.packages.sprybs)(recoveredValue178)).spr_u2509__u2542_();
                              int recoveredValue183;
                              joinrecoveredValue180: {
                        if (recoveredValue179 == null) {
                                 recoveredValue183 = (int)(0);
                                 break joinrecoveredValue180;
                              } else {
                                 recoveredValue183 = (int)(1);
                                 break joinrecoveredValue180;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u25A5__u2554_((boolean)(((recoveredValue183 & 1) != 0)));
                              int recoveredValue184 = recoveredValue79 + (1);
                              int recoveredValue185 = (int)(recoveredValue184);
                              java.util.Iterator recoveredValue186 = (java.util.Iterator)(recoveredValue77);
                              recoveredValue79 = recoveredValue185;
                              recoveredValue80 = recoveredValue186;
                              continue looprecoveredValue81;
                              }
                              case 4: {
                              com.spire.presentation.packages.sprfrs recoveredValue187 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                              int recoveredValue188 = ((com.spire.presentation.packages.sprfrs)(recoveredValue187)).spr_u2540_();
                              int recoveredValue189 = recoveredValue188;
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2588__u2553_((long)(2L));
                              com.spire.presentation.packages.sprfrs recoveredValue190 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue189));
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue190));
                              com.spire.presentation.packages.sprybs recoveredValue191 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                              com.spire.presentation.drawing.animation.AnimationEffect recoveredValue192 = ((com.spire.presentation.packages.sprybs)(recoveredValue191)).spr_u2509__u2542_();
                              int recoveredValue196;
                              joinrecoveredValue193: {
                        if (recoveredValue192 == null) {
                                 recoveredValue196 = (int)(0);
                                 break joinrecoveredValue193;
                              } else {
                                 recoveredValue196 = (int)(1);
                                 break joinrecoveredValue193;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u25A5__u2554_((boolean)(((recoveredValue196 & 1) != 0)));
                              int recoveredValue197 = recoveredValue79 + (1);
                              int recoveredValue198 = (int)(recoveredValue197);
                              java.util.Iterator recoveredValue199 = (java.util.Iterator)(recoveredValue77);
                              recoveredValue79 = recoveredValue198;
                              recoveredValue80 = recoveredValue199;
                              continue looprecoveredValue81;
                              }
                              case 5: {
                              com.spire.presentation.packages.sprfrs recoveredValue200 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                              int recoveredValue201 = ((com.spire.presentation.packages.sprfrs)(recoveredValue200)).spr_u2540_();
                              int recoveredValue202 = recoveredValue201;
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2588__u2553_((long)(3L));
                              com.spire.presentation.packages.sprfrs recoveredValue203 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue202));
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue203));
                              com.spire.presentation.packages.sprybs recoveredValue204 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                              com.spire.presentation.drawing.animation.AnimationEffect recoveredValue205 = ((com.spire.presentation.packages.sprybs)(recoveredValue204)).spr_u2509__u2542_();
                              int recoveredValue209;
                              joinrecoveredValue206: {
                        if (recoveredValue205 == null) {
                                 recoveredValue209 = (int)(0);
                                 break joinrecoveredValue206;
                              } else {
                                 recoveredValue209 = (int)(1);
                                 break joinrecoveredValue206;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u25A5__u2554_((boolean)(((recoveredValue209 & 1) != 0)));
                              int recoveredValue210 = recoveredValue79 + (1);
                              int recoveredValue211 = (int)(recoveredValue210);
                              java.util.Iterator recoveredValue212 = (java.util.Iterator)(recoveredValue77);
                              recoveredValue79 = recoveredValue211;
                              recoveredValue80 = recoveredValue212;
                              continue looprecoveredValue81;
                              }
                              case 6: {
                              com.spire.presentation.packages.sprfrs recoveredValue213 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                              int recoveredValue214 = ((com.spire.presentation.packages.sprfrs)(recoveredValue213)).spr_u2540_();
                              int recoveredValue215 = recoveredValue214;
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2588__u2553_((long)(4L));
                              com.spire.presentation.packages.sprfrs recoveredValue216 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue215));
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue216));
                              com.spire.presentation.packages.sprybs recoveredValue217 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                              com.spire.presentation.drawing.animation.AnimationEffect recoveredValue218 = ((com.spire.presentation.packages.sprybs)(recoveredValue217)).spr_u2509__u2542_();
                              int recoveredValue222;
                              joinrecoveredValue219: {
                        if (recoveredValue218 == null) {
                                 recoveredValue222 = (int)(0);
                                 break joinrecoveredValue219;
                              } else {
                                 recoveredValue222 = (int)(1);
                                 break joinrecoveredValue219;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u25A5__u2554_((boolean)(((recoveredValue222 & 1) != 0)));
                              int recoveredValue223 = recoveredValue79 + (1);
                              int recoveredValue224 = (int)(recoveredValue223);
                              java.util.Iterator recoveredValue225 = (java.util.Iterator)(recoveredValue77);
                              recoveredValue79 = recoveredValue224;
                              recoveredValue80 = recoveredValue225;
                              continue looprecoveredValue81;
                              }
                              case 7: {
                              com.spire.presentation.packages.sprfrs recoveredValue226 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                              int recoveredValue227 = ((com.spire.presentation.packages.sprfrs)(recoveredValue226)).spr_u2540_();
                              int recoveredValue228 = recoveredValue227;
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2588__u2553_((long)(5L));
                              com.spire.presentation.packages.sprfrs recoveredValue229 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue228));
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue229));
                              com.spire.presentation.packages.sprybs recoveredValue230 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                              com.spire.presentation.drawing.animation.AnimationEffect recoveredValue231 = ((com.spire.presentation.packages.sprybs)(recoveredValue230)).spr_u2509__u2542_();
                              int recoveredValue235;
                              joinrecoveredValue232: {
                        if (recoveredValue231 == null) {
                                 recoveredValue235 = (int)(0);
                                 break joinrecoveredValue232;
                              } else {
                                 recoveredValue235 = (int)(1);
                                 break joinrecoveredValue232;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u25A5__u2554_((boolean)(((recoveredValue235 & 1) != 0)));
                              int recoveredValue236 = recoveredValue79 + (1);
                              int recoveredValue237 = (int)(recoveredValue236);
                              java.util.Iterator recoveredValue238 = (java.util.Iterator)(recoveredValue77);
                              recoveredValue79 = recoveredValue237;
                              recoveredValue80 = recoveredValue238;
                              continue looprecoveredValue81;
                              }
                              default: {
                              com.spire.presentation.packages.sprfrs recoveredValue239 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue138));
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue239));
                              com.spire.presentation.packages.sprybs recoveredValue240 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                              com.spire.presentation.drawing.animation.AnimationEffect recoveredValue241 = ((com.spire.presentation.packages.sprybs)(recoveredValue240)).spr_u2509__u2542_();
                              int recoveredValue245;
                              joinrecoveredValue242: {
                        if (recoveredValue241 == null) {
                                 recoveredValue245 = (int)(0);
                                 break joinrecoveredValue242;
                              } else {
                                 recoveredValue245 = (int)(1);
                                 break joinrecoveredValue242;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue107)).spr_u25A5__u2554_((boolean)(((recoveredValue245 & 1) != 0)));
                              int recoveredValue246 = recoveredValue79 + (1);
                              int recoveredValue247 = (int)(recoveredValue246);
                              java.util.Iterator recoveredValue248 = (java.util.Iterator)(recoveredValue77);
                              recoveredValue79 = recoveredValue247;
                              recoveredValue80 = recoveredValue248;
                              continue looprecoveredValue81;
                              }
                           }
                        } else {
                           int recoveredValue249 = (int)(recoveredValue79);
                           java.util.Iterator recoveredValue250 = (java.util.Iterator)(recoveredValue77);
                           recoveredValue79 = recoveredValue249;
                           recoveredValue80 = recoveredValue250;
                           continue looprecoveredValue81;
                        }
                     } else {
                        int recoveredValue251 = (int)(recoveredValue79);
                        java.util.Iterator recoveredValue252 = (java.util.Iterator)(recoveredValue77);
                        recoveredValue79 = recoveredValue251;
                        recoveredValue80 = recoveredValue252;
                        continue looprecoveredValue81;
                     }
                  } else {
                     java.lang.Object recoveredValue253 = ((java.util.Iterator)(recoveredValue91)).next();
                     com.spire.presentation.drawing.animation.AnimationEffect recoveredValue254 = (com.spire.presentation.drawing.animation.AnimationEffect)((java.lang.Object)(recoveredValue253));
                     com.spire.presentation.drawing.animation.AnimationEffect recoveredValue255 = recoveredValue254;
                     com.spire.presentation.packages.sprvcs recoveredValue256 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue254)).spr_u00A7__u253A_();
                     com.spire.presentation.packages.sprtjt recoveredValue257 = ((com.spire.presentation.packages.sprvcs)(recoveredValue256)).spr_u2159__u2541_();
                     int recoveredValue261;
                     joinrecoveredValue258: {
               if (recoveredValue257 != null) {
                        recoveredValue261 = (int)(0);
                        break joinrecoveredValue258;
                     } else {
                        recoveredValue261 = (int)(1);
                        break joinrecoveredValue258;
                     }
                     }
                     int recoveredValue262 = recoveredValue261;
                     int recoveredValue280;
                     joinrecoveredValue263: {
               if (recoveredValue262 != 0) {
                        recoveredValue280 = (int)(recoveredValue262);
                        break joinrecoveredValue263;
                     } else {
                        com.spire.presentation.ParagraphEx recoveredValue265 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue255)).getStartParagraph();
                        if (recoveredValue265 == null) {
                           recoveredValue280 = (int)(recoveredValue262);
                           break joinrecoveredValue263;
                        } else {
                           com.spire.presentation.ParagraphEx recoveredValue267 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue255)).getEndParagraph();
                           if (recoveredValue267 == null) {
                              recoveredValue280 = (int)(recoveredValue262);
                              break joinrecoveredValue263;
                           } else {
                              com.spire.presentation.ParagraphEx recoveredValue269 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue255)).getStartParagraph();
                              com.spire.presentation.collections.ParagraphCollection recoveredValue270 = ((com.spire.presentation.ParagraphEx)(recoveredValue269)).spr_u2594__u2156_();
                              int recoveredValue277;
                              joinrecoveredValue271: {
                        if (recoveredValue270 == null) {
                                 recoveredValue277 = (int)(1);
                                 break joinrecoveredValue271;
                              } else {
                                 com.spire.presentation.ParagraphEx recoveredValue273 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue255)).getEndParagraph();
                                 com.spire.presentation.collections.ParagraphCollection recoveredValue274 = ((com.spire.presentation.ParagraphEx)(recoveredValue273)).spr_u2594__u2156_();
                                 if (recoveredValue274 != null) {
                                    recoveredValue277 = (int)(0);
                                    break joinrecoveredValue271;
                                 } else {
                                    recoveredValue277 = (int)(1);
                                    break joinrecoveredValue271;
                                 }
                              }
                              }
                              int recoveredValue278 = recoveredValue277;
                              recoveredValue280 = (int)(recoveredValue278);
                              break joinrecoveredValue263;
                           }
                        }
                     }
                     }
                     if (recoveredValue280 == 0) {
                        int recoveredValue281 = (int)(recoveredValue280);
                        recoveredValue92 = recoveredValue281;
                        continue looprecoveredValue93;
                     } else {
                        if (recoveredValue280 == 0) {
                           com.spire.presentation.packages.sprely.spr_u2586__u2584_((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86), (int)(recoveredValue79));
                           boolean recoveredValue282 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u2026_;
                           if ((recoveredValue282 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprzru recoveredValue283 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                              if (!(recoveredValue283 != null)) {
                                 com.spire.presentation.packages.sprecr recoveredValue287 = new com.spire.presentation.packages.sprecr((java.lang.String)((com.spire.presentation.packages.sprvtb.spr_u2156__u201C_((java.lang.String)(("\u007f;H&HiS'\u001a+O V-\u001a%S:Ng"))))));
                                 throw recoveredValue287;
                              }
                              com.spire.presentation.packages.sprzru recoveredValue288 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                              com.spire.presentation.packages.sprrxs recoveredValue289 = ((com.spire.presentation.packages.sprzru)(recoveredValue288)).spr_u2528__u2578_();
                              java.lang.String recoveredValue290 = "bldP";
                              com.spire.presentation.packages.sprgvx recoveredValue291 = ((com.spire.presentation.packages.sprrxs)(recoveredValue289)).spr_u25A7__u2506_((java.lang.String)(recoveredValue290));
                              com.spire.presentation.packages.sprvzs recoveredValue292 = ((com.spire.presentation.packages.sprgvx)(recoveredValue291)).spr_u2514__u2022_();
                              com.spire.presentation.packages.sprept recoveredValue293 = (com.spire.presentation.packages.sprept)((java.lang.Object)(recoveredValue292));
                              com.spire.presentation.packages.sprept recoveredValue294 = recoveredValue293;
                              com.spire.presentation.packages.sprybs recoveredValue295 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                              com.spire.presentation.IShape recoveredValue296 = ((com.spire.presentation.packages.sprybs)(recoveredValue295)).spr_u2544__u253A_();
                              joinrecoveredValue297: {
                        if (recoveredValue296 == null) {
                                 
                                 break joinrecoveredValue297;
                              } else {
                                 com.spire.presentation.packages.sprybs recoveredValue299 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                                 com.spire.presentation.IShape recoveredValue300 = ((com.spire.presentation.packages.sprybs)(recoveredValue299)).spr_u2544__u253A_();
                                 java.lang.String recoveredValue301 = com.spire.presentation.packages.sprely.spr_u2588__u2584_((com.spire.presentation.IShape)(recoveredValue300));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2580__u2555_((java.lang.String)(recoveredValue301));
                                 
                                 break joinrecoveredValue297;
                              }
                              }
                              long recoveredValue303 = (long)(recoveredValue79);
                              ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2019__u2554_((long)(recoveredValue303));
                              com.spire.presentation.packages.sprybs recoveredValue304 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                              com.spire.presentation.packages.sprwvn recoveredValue305 = ((com.spire.presentation.packages.sprybs)(recoveredValue304)).spr_u253D__u2542_();
                              int recoveredValue306 = ((com.spire.presentation.packages.sprwvn)(recoveredValue305)).size();
                              int recoveredValue310;
                              joinrecoveredValue307: {
                        if (recoveredValue306 <= 1) {
                                 recoveredValue310 = (int)(0);
                                 break joinrecoveredValue307;
                              } else {
                                 recoveredValue310 = (int)(1);
                                 break joinrecoveredValue307;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2587__u2555_((boolean)(((recoveredValue310 & 1) != 0)));
                              com.spire.presentation.packages.sprybs recoveredValue311 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                              int recoveredValue312 = ((com.spire.presentation.packages.sprybs)(recoveredValue311)).spr_u2526__u2542_();
                              java.lang.String recoveredValue320;
                              joinrecoveredValue313: {
                        if (recoveredValue312 != -2147483648) {
                                 com.spire.presentation.packages.sprybs recoveredValue314 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                                 int recoveredValue315 = ((com.spire.presentation.packages.sprybs)(recoveredValue314)).spr_u2526__u2542_();
                                 java.lang.String recoveredValue316 = java.lang.Integer.toString((int)(recoveredValue315));
                                 recoveredValue320 = (java.lang.String)(recoveredValue316);
                                 break joinrecoveredValue313;
                              } else {
                                 java.lang.String recoveredValue318 = "indefinite";
                                 recoveredValue320 = (java.lang.String)(recoveredValue318);
                                 break joinrecoveredValue313;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u322E__u20DE__u2554_((java.lang.String)(recoveredValue320));
                              com.spire.presentation.packages.sprybs recoveredValue321 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                              boolean recoveredValue322 = ((com.spire.presentation.packages.sprybs)(recoveredValue321)).spr_u233A__u2542_();
                              ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2591__u2553_((boolean)(recoveredValue322));
                              com.spire.presentation.packages.sprfrs recoveredValue323 = com.spire.presentation.packages.sprfrs.spr_u201D_;
                              int recoveredValue324 = ((com.spire.presentation.packages.sprfrs)(recoveredValue323)).spr_u2540_();
                              int recoveredValue325 = recoveredValue324;
                              int[] recoveredValue326 = com.spire.presentation.packages.sprzky.spr_u2031_;
                              com.spire.presentation.drawing.animation.ParagraphBuildType recoveredValue327 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).getParagraphBuildType();
                              int recoveredValue328 = ((com.spire.presentation.drawing.animation.ParagraphBuildType)(recoveredValue327)).ordinal();
                              int recoveredValue329 = recoveredValue326[recoveredValue328];
                              switch ((int)(recoveredValue329)) {
                                 case 1: {
                                 com.spire.presentation.packages.sprfrs recoveredValue330 = com.spire.presentation.packages.sprfrs.spr_u00B6_;
                                 int recoveredValue331 = (int)(recoveredValue325);
                                 com.spire.presentation.packages.sprfrs recoveredValue332 = (com.spire.presentation.packages.sprfrs)(recoveredValue330);
                                 looprecoveredValue333: while (true) {
                                    if (0 != 0) {
                                       int recoveredValue334 = (int)(recoveredValue331);
                                       com.spire.presentation.packages.sprfrs recoveredValue335 = (com.spire.presentation.packages.sprfrs)(recoveredValue332);
                                       recoveredValue331 = recoveredValue334;
                                       recoveredValue332 = recoveredValue335;
                                       continue looprecoveredValue333;
                                    } else {
                                       int recoveredValue336 = ((com.spire.presentation.packages.sprfrs)(recoveredValue332)).spr_u2540_();
                                       int recoveredValue337 = recoveredValue336;
                                       com.spire.presentation.packages.sprfrs recoveredValue338 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue337));
                                       ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue338));
                                       com.spire.presentation.packages.sprybs recoveredValue339 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                                       com.spire.presentation.drawing.animation.AnimationEffect recoveredValue340 = ((com.spire.presentation.packages.sprybs)(recoveredValue339)).spr_u2509__u2542_();
                                       int recoveredValue344;
                                       joinrecoveredValue341: {
                                 if (recoveredValue340 == null) {
                                          recoveredValue344 = (int)(0);
                                          break joinrecoveredValue341;
                                       } else {
                                          recoveredValue344 = (int)(1);
                                          break joinrecoveredValue341;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u25A5__u2554_((boolean)(((recoveredValue344 & 1) != 0)));
                                       int recoveredValue345 = recoveredValue79 + (1);
                                       int recoveredValue346 = (int)(recoveredValue345);
                                       java.util.Iterator recoveredValue347 = (java.util.Iterator)(recoveredValue77);
                                       recoveredValue79 = recoveredValue346;
                                       recoveredValue80 = recoveredValue347;
                                       continue looprecoveredValue81;
                                    }
                                 }
                                 }
                                 case 2: {
                                 com.spire.presentation.packages.sprfrs recoveredValue348 = com.spire.presentation.packages.sprfrs.spr_u2026_;
                                 int recoveredValue349 = ((com.spire.presentation.packages.sprfrs)(recoveredValue348)).spr_u2540_();
                                 int recoveredValue350 = recoveredValue349;
                                 com.spire.presentation.packages.sprfrs recoveredValue351 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue350));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue351));
                                 com.spire.presentation.packages.sprybs recoveredValue352 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue353 = ((com.spire.presentation.packages.sprybs)(recoveredValue352)).spr_u2509__u2542_();
                                 int recoveredValue357;
                                 joinrecoveredValue354: {
                           if (recoveredValue353 == null) {
                                    recoveredValue357 = (int)(0);
                                    break joinrecoveredValue354;
                                 } else {
                                    recoveredValue357 = (int)(1);
                                    break joinrecoveredValue354;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u25A5__u2554_((boolean)(((recoveredValue357 & 1) != 0)));
                                 int recoveredValue358 = recoveredValue79 + (1);
                                 int recoveredValue359 = (int)(recoveredValue358);
                                 java.util.Iterator recoveredValue360 = (java.util.Iterator)(recoveredValue77);
                                 recoveredValue79 = recoveredValue359;
                                 recoveredValue80 = recoveredValue360;
                                 continue looprecoveredValue81;
                                 }
                                 case 3: {
                                 com.spire.presentation.packages.sprfrs recoveredValue361 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                 int recoveredValue362 = ((com.spire.presentation.packages.sprfrs)(recoveredValue361)).spr_u2540_();
                                 int recoveredValue363 = recoveredValue362;
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2588__u2553_((long)(1L));
                                 com.spire.presentation.packages.sprfrs recoveredValue364 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue363));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue364));
                                 com.spire.presentation.packages.sprybs recoveredValue365 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue366 = ((com.spire.presentation.packages.sprybs)(recoveredValue365)).spr_u2509__u2542_();
                                 int recoveredValue370;
                                 joinrecoveredValue367: {
                           if (recoveredValue366 == null) {
                                    recoveredValue370 = (int)(0);
                                    break joinrecoveredValue367;
                                 } else {
                                    recoveredValue370 = (int)(1);
                                    break joinrecoveredValue367;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u25A5__u2554_((boolean)(((recoveredValue370 & 1) != 0)));
                                 int recoveredValue371 = recoveredValue79 + (1);
                                 int recoveredValue372 = (int)(recoveredValue371);
                                 java.util.Iterator recoveredValue373 = (java.util.Iterator)(recoveredValue77);
                                 recoveredValue79 = recoveredValue372;
                                 recoveredValue80 = recoveredValue373;
                                 continue looprecoveredValue81;
                                 }
                                 case 4: {
                                 com.spire.presentation.packages.sprfrs recoveredValue374 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                 int recoveredValue375 = ((com.spire.presentation.packages.sprfrs)(recoveredValue374)).spr_u2540_();
                                 int recoveredValue376 = recoveredValue375;
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2588__u2553_((long)(2L));
                                 com.spire.presentation.packages.sprfrs recoveredValue377 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue376));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue377));
                                 com.spire.presentation.packages.sprybs recoveredValue378 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue379 = ((com.spire.presentation.packages.sprybs)(recoveredValue378)).spr_u2509__u2542_();
                                 int recoveredValue383;
                                 joinrecoveredValue380: {
                           if (recoveredValue379 == null) {
                                    recoveredValue383 = (int)(0);
                                    break joinrecoveredValue380;
                                 } else {
                                    recoveredValue383 = (int)(1);
                                    break joinrecoveredValue380;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u25A5__u2554_((boolean)(((recoveredValue383 & 1) != 0)));
                                 int recoveredValue384 = recoveredValue79 + (1);
                                 int recoveredValue385 = (int)(recoveredValue384);
                                 java.util.Iterator recoveredValue386 = (java.util.Iterator)(recoveredValue77);
                                 recoveredValue79 = recoveredValue385;
                                 recoveredValue80 = recoveredValue386;
                                 continue looprecoveredValue81;
                                 }
                                 case 5: {
                                 com.spire.presentation.packages.sprfrs recoveredValue387 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                 int recoveredValue388 = ((com.spire.presentation.packages.sprfrs)(recoveredValue387)).spr_u2540_();
                                 int recoveredValue389 = recoveredValue388;
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2588__u2553_((long)(3L));
                                 com.spire.presentation.packages.sprfrs recoveredValue390 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue389));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue390));
                                 com.spire.presentation.packages.sprybs recoveredValue391 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue392 = ((com.spire.presentation.packages.sprybs)(recoveredValue391)).spr_u2509__u2542_();
                                 int recoveredValue396;
                                 joinrecoveredValue393: {
                           if (recoveredValue392 == null) {
                                    recoveredValue396 = (int)(0);
                                    break joinrecoveredValue393;
                                 } else {
                                    recoveredValue396 = (int)(1);
                                    break joinrecoveredValue393;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u25A5__u2554_((boolean)(((recoveredValue396 & 1) != 0)));
                                 int recoveredValue397 = recoveredValue79 + (1);
                                 int recoveredValue398 = (int)(recoveredValue397);
                                 java.util.Iterator recoveredValue399 = (java.util.Iterator)(recoveredValue77);
                                 recoveredValue79 = recoveredValue398;
                                 recoveredValue80 = recoveredValue399;
                                 continue looprecoveredValue81;
                                 }
                                 case 6: {
                                 com.spire.presentation.packages.sprfrs recoveredValue400 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                 int recoveredValue401 = ((com.spire.presentation.packages.sprfrs)(recoveredValue400)).spr_u2540_();
                                 int recoveredValue402 = recoveredValue401;
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2588__u2553_((long)(4L));
                                 com.spire.presentation.packages.sprfrs recoveredValue403 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue402));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue403));
                                 com.spire.presentation.packages.sprybs recoveredValue404 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue405 = ((com.spire.presentation.packages.sprybs)(recoveredValue404)).spr_u2509__u2542_();
                                 int recoveredValue409;
                                 joinrecoveredValue406: {
                           if (recoveredValue405 == null) {
                                    recoveredValue409 = (int)(0);
                                    break joinrecoveredValue406;
                                 } else {
                                    recoveredValue409 = (int)(1);
                                    break joinrecoveredValue406;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u25A5__u2554_((boolean)(((recoveredValue409 & 1) != 0)));
                                 int recoveredValue410 = recoveredValue79 + (1);
                                 int recoveredValue411 = (int)(recoveredValue410);
                                 java.util.Iterator recoveredValue412 = (java.util.Iterator)(recoveredValue77);
                                 recoveredValue79 = recoveredValue411;
                                 recoveredValue80 = recoveredValue412;
                                 continue looprecoveredValue81;
                                 }
                                 case 7: {
                                 com.spire.presentation.packages.sprfrs recoveredValue413 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                 int recoveredValue414 = ((com.spire.presentation.packages.sprfrs)(recoveredValue413)).spr_u2540_();
                                 int recoveredValue415 = recoveredValue414;
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2588__u2553_((long)(5L));
                                 com.spire.presentation.packages.sprfrs recoveredValue416 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue415));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue416));
                                 com.spire.presentation.packages.sprybs recoveredValue417 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue418 = ((com.spire.presentation.packages.sprybs)(recoveredValue417)).spr_u2509__u2542_();
                                 int recoveredValue422;
                                 joinrecoveredValue419: {
                           if (recoveredValue418 == null) {
                                    recoveredValue422 = (int)(0);
                                    break joinrecoveredValue419;
                                 } else {
                                    recoveredValue422 = (int)(1);
                                    break joinrecoveredValue419;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u25A5__u2554_((boolean)(((recoveredValue422 & 1) != 0)));
                                 int recoveredValue423 = recoveredValue79 + (1);
                                 int recoveredValue424 = (int)(recoveredValue423);
                                 java.util.Iterator recoveredValue425 = (java.util.Iterator)(recoveredValue77);
                                 recoveredValue79 = recoveredValue424;
                                 recoveredValue80 = recoveredValue425;
                                 continue looprecoveredValue81;
                                 }
                                 default: {
                                 com.spire.presentation.packages.sprfrs recoveredValue426 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue325));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue426));
                                 com.spire.presentation.packages.sprybs recoveredValue427 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue86)).spr_u00A7__u253A_();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue428 = ((com.spire.presentation.packages.sprybs)(recoveredValue427)).spr_u2509__u2542_();
                                 int recoveredValue432;
                                 joinrecoveredValue429: {
                           if (recoveredValue428 == null) {
                                    recoveredValue432 = (int)(0);
                                    break joinrecoveredValue429;
                                 } else {
                                    recoveredValue432 = (int)(1);
                                    break joinrecoveredValue429;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue294)).spr_u25A5__u2554_((boolean)(((recoveredValue432 & 1) != 0)));
                                 int recoveredValue433 = recoveredValue79 + (1);
                                 int recoveredValue434 = (int)(recoveredValue433);
                                 java.util.Iterator recoveredValue435 = (java.util.Iterator)(recoveredValue77);
                                 recoveredValue79 = recoveredValue434;
                                 recoveredValue80 = recoveredValue435;
                                 continue looprecoveredValue81;
                                 }
                              }
                           } else {
                              int recoveredValue436 = (int)(recoveredValue79);
                              java.util.Iterator recoveredValue437 = (java.util.Iterator)(recoveredValue77);
                              recoveredValue79 = recoveredValue436;
                              recoveredValue80 = recoveredValue437;
                              continue looprecoveredValue81;
                           }
                        } else {
                           int recoveredValue438 = (int)(recoveredValue79);
                           java.util.Iterator recoveredValue439 = (java.util.Iterator)(recoveredValue77);
                           recoveredValue79 = recoveredValue438;
                           recoveredValue80 = recoveredValue439;
                           continue looprecoveredValue81;
                        }
                     }
                  }
               }
            }
         }
         }
         com.spire.presentation.packages.sprzru recoveredValue441 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
         com.spire.presentation.packages.sprgvx[] recoveredValue442 = ((com.spire.presentation.packages.sprzru)(recoveredValue441)).spr_u2587__u254B_();
         int recoveredValue443 = recoveredValue442.length;
         joinrecoveredValue444: {
   if (recoveredValue443 != 0) {
            
            break joinrecoveredValue444;
         } else {
            com.spire.presentation.packages.sprgpt recoveredValue446 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u00AC__u2551_();
            ((com.spire.presentation.packages.sprgpt)(recoveredValue446)).spr_u2023__u2551_((com.spire.presentation.packages.sprzru)(null));
            
            break joinrecoveredValue444;
         }
         }
         com.spire.presentation.collections.AnimationEffectCollection recoveredValue448 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getMainSequence();
         com.spire.presentation.packages.sprcwr recoveredValue449 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue448)).spr_u00A7__u253A_();
         com.spire.presentation.packages.sprwvn recoveredValue450 = ((com.spire.presentation.packages.sprcwr)(recoveredValue449)).spr_u2023__u2542_();
         java.util.Iterator recoveredValue451 = ((java.lang.Iterable)(recoveredValue450)).iterator();
         java.util.Iterator recoveredValue452 = recoveredValue451;
         java.util.Iterator recoveredValue453 = (java.util.Iterator)(recoveredValue451);
         looprecoveredValue454: while (true) {
            boolean recoveredValue455 = ((java.util.Iterator)(recoveredValue453)).hasNext();
            if ((recoveredValue455 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprely.spr_u2326__u2585_((com.spire.presentation.drawing.animation.TimeLine)(arg0), (com.spire.presentation.ShapeCollection)(arg1), (com.spire.presentation.packages.sprjht)(recoveredValue38), (com.spire.presentation.packages.spryvx)(arg3));
               return;
            } else {
               java.lang.Object recoveredValue456 = ((java.util.Iterator)(recoveredValue452)).next();
               com.spire.presentation.packages.sprgvx recoveredValue457 = (com.spire.presentation.packages.sprgvx)((java.lang.Object)(recoveredValue456));
               com.spire.presentation.packages.sprgvx recoveredValue458 = recoveredValue457;
               com.spire.presentation.packages.sprely.spr_u2021__u2585_((com.spire.presentation.packages.sprgvx)(recoveredValue458), (com.spire.presentation.packages.sprjht)(recoveredValue38));
               java.util.Iterator recoveredValue459 = (java.util.Iterator)(recoveredValue452);
               recoveredValue453 = recoveredValue459;
               continue looprecoveredValue454;
            }
         }
      } else {
         com.spire.presentation.packages.sprgvx[] recoveredValue460 = ((com.spire.presentation.packages.sprzru)(recoveredValue70)).spr_u2587__u254B_();
         com.spire.presentation.packages.sprgvx[] recoveredValue461 = recoveredValue460;
         int recoveredValue462 = recoveredValue460.length;
         int recoveredValue463 = recoveredValue462;
         int recoveredValue464 = 0;
         int recoveredValue466 = (int)(recoveredValue464);
         int recoveredValue467 = (int)(0);
         loopExitrecoveredValue465: {
   looprecoveredValue468: while (true) {
            if (recoveredValue467 >= recoveredValue463) {
               
               break loopExitrecoveredValue465;
            } else {
               com.spire.presentation.packages.sprgvx recoveredValue470 = recoveredValue461[recoveredValue466];
               com.spire.presentation.packages.sprgvx recoveredValue471 = recoveredValue470;
               java.lang.String recoveredValue472 = "bldP";
               java.lang.String recoveredValue473 = ((com.spire.presentation.packages.sprgvx)(recoveredValue471)).spr_u232D__uFEFF__u2014_();
               boolean recoveredValue474 = ((java.lang.String)(recoveredValue472)).equals((java.lang.Object)(recoveredValue473));
               joinrecoveredValue475: {
         if ((recoveredValue474 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue475;
               } else {
                  com.spire.presentation.packages.sprzru recoveredValue477 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                  ((com.spire.presentation.packages.sprzru)(recoveredValue477)).spr_u2158__u2578_((com.spire.presentation.packages.sprgvx)(recoveredValue471));
                  
                  break joinrecoveredValue475;
               }
               }
               int recoveredValue479 = recoveredValue466 + (1);
               int recoveredValue480 = (int)(recoveredValue479);
               int recoveredValue481 = (int)(recoveredValue479);
               recoveredValue466 = recoveredValue480;
               recoveredValue467 = recoveredValue481;
               continue looprecoveredValue468;
            }
         }
         }
         int recoveredValue482 = 0;
         com.spire.presentation.collections.TextAnimationCollection recoveredValue483 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getTextAnimations();
         java.util.Iterator recoveredValue484 = ((java.lang.Iterable)(recoveredValue483)).iterator();
         java.util.Iterator recoveredValue485 = recoveredValue484;
         int recoveredValue487 = (int)(recoveredValue482);
         java.util.Iterator recoveredValue488 = (java.util.Iterator)(recoveredValue484);
         int recoveredValue848;
         loopExitrecoveredValue486: {
   looprecoveredValue489: while (true) {
            boolean recoveredValue490 = ((java.util.Iterator)(recoveredValue488)).hasNext();
            if ((recoveredValue490 ? 1 : 0) == 0) {
               recoveredValue848 = (int)(recoveredValue487);
               break loopExitrecoveredValue486;
            } else {
               java.lang.Object recoveredValue492 = ((java.util.Iterator)(recoveredValue485)).next();
               com.spire.presentation.drawing.animation.TextAnimation recoveredValue493 = (com.spire.presentation.drawing.animation.TextAnimation)((java.lang.Object)(recoveredValue492));
               com.spire.presentation.drawing.animation.TextAnimation recoveredValue494 = recoveredValue493;
               int recoveredValue495 = 0;
               com.spire.presentation.packages.sprybs recoveredValue496 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
               com.spire.presentation.packages.sprwvn recoveredValue497 = ((com.spire.presentation.packages.sprybs)(recoveredValue496)).spr_u253D__u2542_();
               java.util.Iterator recoveredValue498 = ((java.lang.Iterable)(recoveredValue497)).iterator();
               java.util.Iterator recoveredValue499 = recoveredValue498;
               int recoveredValue500 = (int)(recoveredValue495);
               looprecoveredValue501: while (true) {
                  boolean recoveredValue502 = ((java.util.Iterator)(recoveredValue499)).hasNext();
                  if ((recoveredValue502 ? 1 : 0) == 0) {
                     if (recoveredValue500 == 0) {
                        com.spire.presentation.packages.sprely.spr_u2586__u2584_((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494), (int)(recoveredValue487));
                        boolean recoveredValue503 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u2026_;
                        if ((recoveredValue503 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprzru recoveredValue504 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                           if (!(recoveredValue504 != null)) {
                              com.spire.presentation.packages.sprecr recoveredValue508 = new com.spire.presentation.packages.sprecr((java.lang.String)((com.spire.presentation.packages.sprvtb.spr_u2156__u201C_((java.lang.String)(("\u007f;H&HiS'\u001a+O V-\u001a%S:Ng"))))));
                              throw recoveredValue508;
                           }
                           com.spire.presentation.packages.sprzru recoveredValue509 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                           com.spire.presentation.packages.sprrxs recoveredValue510 = ((com.spire.presentation.packages.sprzru)(recoveredValue509)).spr_u2528__u2578_();
                           java.lang.String recoveredValue511 = "bldP";
                           com.spire.presentation.packages.sprgvx recoveredValue512 = ((com.spire.presentation.packages.sprrxs)(recoveredValue510)).spr_u25A7__u2506_((java.lang.String)(recoveredValue511));
                           com.spire.presentation.packages.sprvzs recoveredValue513 = ((com.spire.presentation.packages.sprgvx)(recoveredValue512)).spr_u2514__u2022_();
                           com.spire.presentation.packages.sprept recoveredValue514 = (com.spire.presentation.packages.sprept)((java.lang.Object)(recoveredValue513));
                           com.spire.presentation.packages.sprept recoveredValue515 = recoveredValue514;
                           com.spire.presentation.packages.sprybs recoveredValue516 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                           com.spire.presentation.IShape recoveredValue517 = ((com.spire.presentation.packages.sprybs)(recoveredValue516)).spr_u2544__u253A_();
                           joinrecoveredValue518: {
                     if (recoveredValue517 == null) {
                              
                              break joinrecoveredValue518;
                           } else {
                              com.spire.presentation.packages.sprybs recoveredValue520 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                              com.spire.presentation.IShape recoveredValue521 = ((com.spire.presentation.packages.sprybs)(recoveredValue520)).spr_u2544__u253A_();
                              java.lang.String recoveredValue522 = com.spire.presentation.packages.sprely.spr_u2588__u2584_((com.spire.presentation.IShape)(recoveredValue521));
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2580__u2555_((java.lang.String)(recoveredValue522));
                              
                              break joinrecoveredValue518;
                           }
                           }
                           long recoveredValue524 = (long)(recoveredValue487);
                           ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2019__u2554_((long)(recoveredValue524));
                           com.spire.presentation.packages.sprybs recoveredValue525 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                           com.spire.presentation.packages.sprwvn recoveredValue526 = ((com.spire.presentation.packages.sprybs)(recoveredValue525)).spr_u253D__u2542_();
                           int recoveredValue527 = ((com.spire.presentation.packages.sprwvn)(recoveredValue526)).size();
                           int recoveredValue531;
                           joinrecoveredValue528: {
                     if (recoveredValue527 <= 1) {
                              recoveredValue531 = (int)(0);
                              break joinrecoveredValue528;
                           } else {
                              recoveredValue531 = (int)(1);
                              break joinrecoveredValue528;
                           }
                           }
                           ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2587__u2555_((boolean)(((recoveredValue531 & 1) != 0)));
                           com.spire.presentation.packages.sprybs recoveredValue532 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                           int recoveredValue533 = ((com.spire.presentation.packages.sprybs)(recoveredValue532)).spr_u2526__u2542_();
                           java.lang.String recoveredValue541;
                           joinrecoveredValue534: {
                     if (recoveredValue533 != -2147483648) {
                              com.spire.presentation.packages.sprybs recoveredValue535 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                              int recoveredValue536 = ((com.spire.presentation.packages.sprybs)(recoveredValue535)).spr_u2526__u2542_();
                              java.lang.String recoveredValue537 = java.lang.Integer.toString((int)(recoveredValue536));
                              recoveredValue541 = (java.lang.String)(recoveredValue537);
                              break joinrecoveredValue534;
                           } else {
                              java.lang.String recoveredValue539 = "indefinite";
                              recoveredValue541 = (java.lang.String)(recoveredValue539);
                              break joinrecoveredValue534;
                           }
                           }
                           ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u322E__u20DE__u2554_((java.lang.String)(recoveredValue541));
                           com.spire.presentation.packages.sprybs recoveredValue542 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                           boolean recoveredValue543 = ((com.spire.presentation.packages.sprybs)(recoveredValue542)).spr_u233A__u2542_();
                           ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2591__u2553_((boolean)(recoveredValue543));
                           com.spire.presentation.packages.sprfrs recoveredValue544 = com.spire.presentation.packages.sprfrs.spr_u201D_;
                           int recoveredValue545 = ((com.spire.presentation.packages.sprfrs)(recoveredValue544)).spr_u2540_();
                           int recoveredValue546 = recoveredValue545;
                           int[] recoveredValue547 = com.spire.presentation.packages.sprzky.spr_u2031_;
                           com.spire.presentation.drawing.animation.ParagraphBuildType recoveredValue548 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).getParagraphBuildType();
                           int recoveredValue549 = ((com.spire.presentation.drawing.animation.ParagraphBuildType)(recoveredValue548)).ordinal();
                           int recoveredValue550 = recoveredValue547[recoveredValue549];
                           switch ((int)(recoveredValue550)) {
                              case 1: {
                              com.spire.presentation.packages.sprfrs recoveredValue551 = com.spire.presentation.packages.sprfrs.spr_u00B6_;
                              int recoveredValue552 = (int)(recoveredValue546);
                              com.spire.presentation.packages.sprfrs recoveredValue553 = (com.spire.presentation.packages.sprfrs)(recoveredValue551);
                              looprecoveredValue554: while (true) {
                                 if (0 != 0) {
                                    int recoveredValue555 = (int)(recoveredValue552);
                                    com.spire.presentation.packages.sprfrs recoveredValue556 = (com.spire.presentation.packages.sprfrs)(recoveredValue553);
                                    recoveredValue552 = recoveredValue555;
                                    recoveredValue553 = recoveredValue556;
                                    continue looprecoveredValue554;
                                 } else {
                                    int recoveredValue557 = ((com.spire.presentation.packages.sprfrs)(recoveredValue553)).spr_u2540_();
                                    int recoveredValue558 = recoveredValue557;
                                    com.spire.presentation.packages.sprfrs recoveredValue559 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue558));
                                    ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue559));
                                    com.spire.presentation.packages.sprybs recoveredValue560 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                                    com.spire.presentation.drawing.animation.AnimationEffect recoveredValue561 = ((com.spire.presentation.packages.sprybs)(recoveredValue560)).spr_u2509__u2542_();
                                    int recoveredValue565;
                                    joinrecoveredValue562: {
                              if (recoveredValue561 == null) {
                                       recoveredValue565 = (int)(0);
                                       break joinrecoveredValue562;
                                    } else {
                                       recoveredValue565 = (int)(1);
                                       break joinrecoveredValue562;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u25A5__u2554_((boolean)(((recoveredValue565 & 1) != 0)));
                                    int recoveredValue566 = recoveredValue487 + (1);
                                    int recoveredValue567 = (int)(recoveredValue566);
                                    java.util.Iterator recoveredValue568 = (java.util.Iterator)(recoveredValue485);
                                    recoveredValue487 = recoveredValue567;
                                    recoveredValue488 = recoveredValue568;
                                    continue looprecoveredValue489;
                                 }
                              }
                              }
                              case 2: {
                              com.spire.presentation.packages.sprfrs recoveredValue569 = com.spire.presentation.packages.sprfrs.spr_u2026_;
                              int recoveredValue570 = ((com.spire.presentation.packages.sprfrs)(recoveredValue569)).spr_u2540_();
                              int recoveredValue571 = recoveredValue570;
                              com.spire.presentation.packages.sprfrs recoveredValue572 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue571));
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue572));
                              com.spire.presentation.packages.sprybs recoveredValue573 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                              com.spire.presentation.drawing.animation.AnimationEffect recoveredValue574 = ((com.spire.presentation.packages.sprybs)(recoveredValue573)).spr_u2509__u2542_();
                              int recoveredValue578;
                              joinrecoveredValue575: {
                        if (recoveredValue574 == null) {
                                 recoveredValue578 = (int)(0);
                                 break joinrecoveredValue575;
                              } else {
                                 recoveredValue578 = (int)(1);
                                 break joinrecoveredValue575;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u25A5__u2554_((boolean)(((recoveredValue578 & 1) != 0)));
                              int recoveredValue579 = recoveredValue487 + (1);
                              int recoveredValue580 = (int)(recoveredValue579);
                              java.util.Iterator recoveredValue581 = (java.util.Iterator)(recoveredValue485);
                              recoveredValue487 = recoveredValue580;
                              recoveredValue488 = recoveredValue581;
                              continue looprecoveredValue489;
                              }
                              case 3: {
                              com.spire.presentation.packages.sprfrs recoveredValue582 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                              int recoveredValue583 = ((com.spire.presentation.packages.sprfrs)(recoveredValue582)).spr_u2540_();
                              int recoveredValue584 = recoveredValue583;
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2588__u2553_((long)(1L));
                              com.spire.presentation.packages.sprfrs recoveredValue585 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue584));
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue585));
                              com.spire.presentation.packages.sprybs recoveredValue586 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                              com.spire.presentation.drawing.animation.AnimationEffect recoveredValue587 = ((com.spire.presentation.packages.sprybs)(recoveredValue586)).spr_u2509__u2542_();
                              int recoveredValue591;
                              joinrecoveredValue588: {
                        if (recoveredValue587 == null) {
                                 recoveredValue591 = (int)(0);
                                 break joinrecoveredValue588;
                              } else {
                                 recoveredValue591 = (int)(1);
                                 break joinrecoveredValue588;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u25A5__u2554_((boolean)(((recoveredValue591 & 1) != 0)));
                              int recoveredValue592 = recoveredValue487 + (1);
                              int recoveredValue593 = (int)(recoveredValue592);
                              java.util.Iterator recoveredValue594 = (java.util.Iterator)(recoveredValue485);
                              recoveredValue487 = recoveredValue593;
                              recoveredValue488 = recoveredValue594;
                              continue looprecoveredValue489;
                              }
                              case 4: {
                              com.spire.presentation.packages.sprfrs recoveredValue595 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                              int recoveredValue596 = ((com.spire.presentation.packages.sprfrs)(recoveredValue595)).spr_u2540_();
                              int recoveredValue597 = recoveredValue596;
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2588__u2553_((long)(2L));
                              com.spire.presentation.packages.sprfrs recoveredValue598 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue597));
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue598));
                              com.spire.presentation.packages.sprybs recoveredValue599 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                              com.spire.presentation.drawing.animation.AnimationEffect recoveredValue600 = ((com.spire.presentation.packages.sprybs)(recoveredValue599)).spr_u2509__u2542_();
                              int recoveredValue604;
                              joinrecoveredValue601: {
                        if (recoveredValue600 == null) {
                                 recoveredValue604 = (int)(0);
                                 break joinrecoveredValue601;
                              } else {
                                 recoveredValue604 = (int)(1);
                                 break joinrecoveredValue601;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u25A5__u2554_((boolean)(((recoveredValue604 & 1) != 0)));
                              int recoveredValue605 = recoveredValue487 + (1);
                              int recoveredValue606 = (int)(recoveredValue605);
                              java.util.Iterator recoveredValue607 = (java.util.Iterator)(recoveredValue485);
                              recoveredValue487 = recoveredValue606;
                              recoveredValue488 = recoveredValue607;
                              continue looprecoveredValue489;
                              }
                              case 5: {
                              com.spire.presentation.packages.sprfrs recoveredValue608 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                              int recoveredValue609 = ((com.spire.presentation.packages.sprfrs)(recoveredValue608)).spr_u2540_();
                              int recoveredValue610 = recoveredValue609;
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2588__u2553_((long)(3L));
                              com.spire.presentation.packages.sprfrs recoveredValue611 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue610));
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue611));
                              com.spire.presentation.packages.sprybs recoveredValue612 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                              com.spire.presentation.drawing.animation.AnimationEffect recoveredValue613 = ((com.spire.presentation.packages.sprybs)(recoveredValue612)).spr_u2509__u2542_();
                              int recoveredValue617;
                              joinrecoveredValue614: {
                        if (recoveredValue613 == null) {
                                 recoveredValue617 = (int)(0);
                                 break joinrecoveredValue614;
                              } else {
                                 recoveredValue617 = (int)(1);
                                 break joinrecoveredValue614;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u25A5__u2554_((boolean)(((recoveredValue617 & 1) != 0)));
                              int recoveredValue618 = recoveredValue487 + (1);
                              int recoveredValue619 = (int)(recoveredValue618);
                              java.util.Iterator recoveredValue620 = (java.util.Iterator)(recoveredValue485);
                              recoveredValue487 = recoveredValue619;
                              recoveredValue488 = recoveredValue620;
                              continue looprecoveredValue489;
                              }
                              case 6: {
                              com.spire.presentation.packages.sprfrs recoveredValue621 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                              int recoveredValue622 = ((com.spire.presentation.packages.sprfrs)(recoveredValue621)).spr_u2540_();
                              int recoveredValue623 = recoveredValue622;
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2588__u2553_((long)(4L));
                              com.spire.presentation.packages.sprfrs recoveredValue624 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue623));
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue624));
                              com.spire.presentation.packages.sprybs recoveredValue625 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                              com.spire.presentation.drawing.animation.AnimationEffect recoveredValue626 = ((com.spire.presentation.packages.sprybs)(recoveredValue625)).spr_u2509__u2542_();
                              int recoveredValue630;
                              joinrecoveredValue627: {
                        if (recoveredValue626 == null) {
                                 recoveredValue630 = (int)(0);
                                 break joinrecoveredValue627;
                              } else {
                                 recoveredValue630 = (int)(1);
                                 break joinrecoveredValue627;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u25A5__u2554_((boolean)(((recoveredValue630 & 1) != 0)));
                              int recoveredValue631 = recoveredValue487 + (1);
                              int recoveredValue632 = (int)(recoveredValue631);
                              java.util.Iterator recoveredValue633 = (java.util.Iterator)(recoveredValue485);
                              recoveredValue487 = recoveredValue632;
                              recoveredValue488 = recoveredValue633;
                              continue looprecoveredValue489;
                              }
                              case 7: {
                              com.spire.presentation.packages.sprfrs recoveredValue634 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                              int recoveredValue635 = ((com.spire.presentation.packages.sprfrs)(recoveredValue634)).spr_u2540_();
                              int recoveredValue636 = recoveredValue635;
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2588__u2553_((long)(5L));
                              com.spire.presentation.packages.sprfrs recoveredValue637 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue636));
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue637));
                              com.spire.presentation.packages.sprybs recoveredValue638 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                              com.spire.presentation.drawing.animation.AnimationEffect recoveredValue639 = ((com.spire.presentation.packages.sprybs)(recoveredValue638)).spr_u2509__u2542_();
                              int recoveredValue643;
                              joinrecoveredValue640: {
                        if (recoveredValue639 == null) {
                                 recoveredValue643 = (int)(0);
                                 break joinrecoveredValue640;
                              } else {
                                 recoveredValue643 = (int)(1);
                                 break joinrecoveredValue640;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u25A5__u2554_((boolean)(((recoveredValue643 & 1) != 0)));
                              int recoveredValue644 = recoveredValue487 + (1);
                              int recoveredValue645 = (int)(recoveredValue644);
                              java.util.Iterator recoveredValue646 = (java.util.Iterator)(recoveredValue485);
                              recoveredValue487 = recoveredValue645;
                              recoveredValue488 = recoveredValue646;
                              continue looprecoveredValue489;
                              }
                              default: {
                              com.spire.presentation.packages.sprfrs recoveredValue647 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue546));
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue647));
                              com.spire.presentation.packages.sprybs recoveredValue648 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                              com.spire.presentation.drawing.animation.AnimationEffect recoveredValue649 = ((com.spire.presentation.packages.sprybs)(recoveredValue648)).spr_u2509__u2542_();
                              int recoveredValue653;
                              joinrecoveredValue650: {
                        if (recoveredValue649 == null) {
                                 recoveredValue653 = (int)(0);
                                 break joinrecoveredValue650;
                              } else {
                                 recoveredValue653 = (int)(1);
                                 break joinrecoveredValue650;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue515)).spr_u25A5__u2554_((boolean)(((recoveredValue653 & 1) != 0)));
                              int recoveredValue654 = recoveredValue487 + (1);
                              int recoveredValue655 = (int)(recoveredValue654);
                              java.util.Iterator recoveredValue656 = (java.util.Iterator)(recoveredValue485);
                              recoveredValue487 = recoveredValue655;
                              recoveredValue488 = recoveredValue656;
                              continue looprecoveredValue489;
                              }
                           }
                        } else {
                           int recoveredValue657 = (int)(recoveredValue487);
                           java.util.Iterator recoveredValue658 = (java.util.Iterator)(recoveredValue485);
                           recoveredValue487 = recoveredValue657;
                           recoveredValue488 = recoveredValue658;
                           continue looprecoveredValue489;
                        }
                     } else {
                        int recoveredValue659 = (int)(recoveredValue487);
                        java.util.Iterator recoveredValue660 = (java.util.Iterator)(recoveredValue485);
                        recoveredValue487 = recoveredValue659;
                        recoveredValue488 = recoveredValue660;
                        continue looprecoveredValue489;
                     }
                  } else {
                     java.lang.Object recoveredValue661 = ((java.util.Iterator)(recoveredValue499)).next();
                     com.spire.presentation.drawing.animation.AnimationEffect recoveredValue662 = (com.spire.presentation.drawing.animation.AnimationEffect)((java.lang.Object)(recoveredValue661));
                     com.spire.presentation.drawing.animation.AnimationEffect recoveredValue663 = recoveredValue662;
                     com.spire.presentation.packages.sprvcs recoveredValue664 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue662)).spr_u00A7__u253A_();
                     com.spire.presentation.packages.sprtjt recoveredValue665 = ((com.spire.presentation.packages.sprvcs)(recoveredValue664)).spr_u2159__u2541_();
                     int recoveredValue669;
                     joinrecoveredValue666: {
               if (recoveredValue665 != null) {
                        recoveredValue669 = (int)(0);
                        break joinrecoveredValue666;
                     } else {
                        recoveredValue669 = (int)(1);
                        break joinrecoveredValue666;
                     }
                     }
                     int recoveredValue670 = recoveredValue669;
                     int recoveredValue688;
                     joinrecoveredValue671: {
               if (recoveredValue670 != 0) {
                        recoveredValue688 = (int)(recoveredValue670);
                        break joinrecoveredValue671;
                     } else {
                        com.spire.presentation.ParagraphEx recoveredValue673 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue663)).getStartParagraph();
                        if (recoveredValue673 == null) {
                           recoveredValue688 = (int)(recoveredValue670);
                           break joinrecoveredValue671;
                        } else {
                           com.spire.presentation.ParagraphEx recoveredValue675 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue663)).getEndParagraph();
                           if (recoveredValue675 == null) {
                              recoveredValue688 = (int)(recoveredValue670);
                              break joinrecoveredValue671;
                           } else {
                              com.spire.presentation.ParagraphEx recoveredValue677 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue663)).getStartParagraph();
                              com.spire.presentation.collections.ParagraphCollection recoveredValue678 = ((com.spire.presentation.ParagraphEx)(recoveredValue677)).spr_u2594__u2156_();
                              int recoveredValue685;
                              joinrecoveredValue679: {
                        if (recoveredValue678 == null) {
                                 recoveredValue685 = (int)(1);
                                 break joinrecoveredValue679;
                              } else {
                                 com.spire.presentation.ParagraphEx recoveredValue681 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue663)).getEndParagraph();
                                 com.spire.presentation.collections.ParagraphCollection recoveredValue682 = ((com.spire.presentation.ParagraphEx)(recoveredValue681)).spr_u2594__u2156_();
                                 if (recoveredValue682 != null) {
                                    recoveredValue685 = (int)(0);
                                    break joinrecoveredValue679;
                                 } else {
                                    recoveredValue685 = (int)(1);
                                    break joinrecoveredValue679;
                                 }
                              }
                              }
                              int recoveredValue686 = recoveredValue685;
                              recoveredValue688 = (int)(recoveredValue686);
                              break joinrecoveredValue671;
                           }
                        }
                     }
                     }
                     if (recoveredValue688 == 0) {
                        int recoveredValue689 = (int)(recoveredValue688);
                        recoveredValue500 = recoveredValue689;
                        continue looprecoveredValue501;
                     } else {
                        if (recoveredValue688 == 0) {
                           com.spire.presentation.packages.sprely.spr_u2586__u2584_((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494), (int)(recoveredValue487));
                           boolean recoveredValue690 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u2026_;
                           if ((recoveredValue690 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprzru recoveredValue691 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                              if (!(recoveredValue691 != null)) {
                                 com.spire.presentation.packages.sprecr recoveredValue695 = new com.spire.presentation.packages.sprecr((java.lang.String)((com.spire.presentation.packages.sprvtb.spr_u2156__u201C_((java.lang.String)(("\u007f;H&HiS'\u001a+O V-\u001a%S:Ng"))))));
                                 throw recoveredValue695;
                              }
                              com.spire.presentation.packages.sprzru recoveredValue696 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                              com.spire.presentation.packages.sprrxs recoveredValue697 = ((com.spire.presentation.packages.sprzru)(recoveredValue696)).spr_u2528__u2578_();
                              java.lang.String recoveredValue698 = "bldP";
                              com.spire.presentation.packages.sprgvx recoveredValue699 = ((com.spire.presentation.packages.sprrxs)(recoveredValue697)).spr_u25A7__u2506_((java.lang.String)(recoveredValue698));
                              com.spire.presentation.packages.sprvzs recoveredValue700 = ((com.spire.presentation.packages.sprgvx)(recoveredValue699)).spr_u2514__u2022_();
                              com.spire.presentation.packages.sprept recoveredValue701 = (com.spire.presentation.packages.sprept)((java.lang.Object)(recoveredValue700));
                              com.spire.presentation.packages.sprept recoveredValue702 = recoveredValue701;
                              com.spire.presentation.packages.sprybs recoveredValue703 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                              com.spire.presentation.IShape recoveredValue704 = ((com.spire.presentation.packages.sprybs)(recoveredValue703)).spr_u2544__u253A_();
                              joinrecoveredValue705: {
                        if (recoveredValue704 == null) {
                                 
                                 break joinrecoveredValue705;
                              } else {
                                 com.spire.presentation.packages.sprybs recoveredValue707 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                                 com.spire.presentation.IShape recoveredValue708 = ((com.spire.presentation.packages.sprybs)(recoveredValue707)).spr_u2544__u253A_();
                                 java.lang.String recoveredValue709 = com.spire.presentation.packages.sprely.spr_u2588__u2584_((com.spire.presentation.IShape)(recoveredValue708));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2580__u2555_((java.lang.String)(recoveredValue709));
                                 
                                 break joinrecoveredValue705;
                              }
                              }
                              long recoveredValue711 = (long)(recoveredValue487);
                              ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2019__u2554_((long)(recoveredValue711));
                              com.spire.presentation.packages.sprybs recoveredValue712 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                              com.spire.presentation.packages.sprwvn recoveredValue713 = ((com.spire.presentation.packages.sprybs)(recoveredValue712)).spr_u253D__u2542_();
                              int recoveredValue714 = ((com.spire.presentation.packages.sprwvn)(recoveredValue713)).size();
                              int recoveredValue718;
                              joinrecoveredValue715: {
                        if (recoveredValue714 <= 1) {
                                 recoveredValue718 = (int)(0);
                                 break joinrecoveredValue715;
                              } else {
                                 recoveredValue718 = (int)(1);
                                 break joinrecoveredValue715;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2587__u2555_((boolean)(((recoveredValue718 & 1) != 0)));
                              com.spire.presentation.packages.sprybs recoveredValue719 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                              int recoveredValue720 = ((com.spire.presentation.packages.sprybs)(recoveredValue719)).spr_u2526__u2542_();
                              java.lang.String recoveredValue728;
                              joinrecoveredValue721: {
                        if (recoveredValue720 != -2147483648) {
                                 com.spire.presentation.packages.sprybs recoveredValue722 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                                 int recoveredValue723 = ((com.spire.presentation.packages.sprybs)(recoveredValue722)).spr_u2526__u2542_();
                                 java.lang.String recoveredValue724 = java.lang.Integer.toString((int)(recoveredValue723));
                                 recoveredValue728 = (java.lang.String)(recoveredValue724);
                                 break joinrecoveredValue721;
                              } else {
                                 java.lang.String recoveredValue726 = "indefinite";
                                 recoveredValue728 = (java.lang.String)(recoveredValue726);
                                 break joinrecoveredValue721;
                              }
                              }
                              ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u322E__u20DE__u2554_((java.lang.String)(recoveredValue728));
                              com.spire.presentation.packages.sprybs recoveredValue729 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                              boolean recoveredValue730 = ((com.spire.presentation.packages.sprybs)(recoveredValue729)).spr_u233A__u2542_();
                              ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2591__u2553_((boolean)(recoveredValue730));
                              com.spire.presentation.packages.sprfrs recoveredValue731 = com.spire.presentation.packages.sprfrs.spr_u201D_;
                              int recoveredValue732 = ((com.spire.presentation.packages.sprfrs)(recoveredValue731)).spr_u2540_();
                              int recoveredValue733 = recoveredValue732;
                              int[] recoveredValue734 = com.spire.presentation.packages.sprzky.spr_u2031_;
                              com.spire.presentation.drawing.animation.ParagraphBuildType recoveredValue735 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).getParagraphBuildType();
                              int recoveredValue736 = ((com.spire.presentation.drawing.animation.ParagraphBuildType)(recoveredValue735)).ordinal();
                              int recoveredValue737 = recoveredValue734[recoveredValue736];
                              switch ((int)(recoveredValue737)) {
                                 case 1: {
                                 com.spire.presentation.packages.sprfrs recoveredValue738 = com.spire.presentation.packages.sprfrs.spr_u00B6_;
                                 int recoveredValue739 = (int)(recoveredValue733);
                                 com.spire.presentation.packages.sprfrs recoveredValue740 = (com.spire.presentation.packages.sprfrs)(recoveredValue738);
                                 looprecoveredValue741: while (true) {
                                    if (0 != 0) {
                                       int recoveredValue742 = (int)(recoveredValue739);
                                       com.spire.presentation.packages.sprfrs recoveredValue743 = (com.spire.presentation.packages.sprfrs)(recoveredValue740);
                                       recoveredValue739 = recoveredValue742;
                                       recoveredValue740 = recoveredValue743;
                                       continue looprecoveredValue741;
                                    } else {
                                       int recoveredValue744 = ((com.spire.presentation.packages.sprfrs)(recoveredValue740)).spr_u2540_();
                                       int recoveredValue745 = recoveredValue744;
                                       com.spire.presentation.packages.sprfrs recoveredValue746 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue745));
                                       ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue746));
                                       com.spire.presentation.packages.sprybs recoveredValue747 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                                       com.spire.presentation.drawing.animation.AnimationEffect recoveredValue748 = ((com.spire.presentation.packages.sprybs)(recoveredValue747)).spr_u2509__u2542_();
                                       int recoveredValue752;
                                       joinrecoveredValue749: {
                                 if (recoveredValue748 == null) {
                                          recoveredValue752 = (int)(0);
                                          break joinrecoveredValue749;
                                       } else {
                                          recoveredValue752 = (int)(1);
                                          break joinrecoveredValue749;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u25A5__u2554_((boolean)(((recoveredValue752 & 1) != 0)));
                                       int recoveredValue753 = recoveredValue487 + (1);
                                       int recoveredValue754 = (int)(recoveredValue753);
                                       java.util.Iterator recoveredValue755 = (java.util.Iterator)(recoveredValue485);
                                       recoveredValue487 = recoveredValue754;
                                       recoveredValue488 = recoveredValue755;
                                       continue looprecoveredValue489;
                                    }
                                 }
                                 }
                                 case 2: {
                                 com.spire.presentation.packages.sprfrs recoveredValue756 = com.spire.presentation.packages.sprfrs.spr_u2026_;
                                 int recoveredValue757 = ((com.spire.presentation.packages.sprfrs)(recoveredValue756)).spr_u2540_();
                                 int recoveredValue758 = recoveredValue757;
                                 com.spire.presentation.packages.sprfrs recoveredValue759 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue758));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue759));
                                 com.spire.presentation.packages.sprybs recoveredValue760 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue761 = ((com.spire.presentation.packages.sprybs)(recoveredValue760)).spr_u2509__u2542_();
                                 int recoveredValue765;
                                 joinrecoveredValue762: {
                           if (recoveredValue761 == null) {
                                    recoveredValue765 = (int)(0);
                                    break joinrecoveredValue762;
                                 } else {
                                    recoveredValue765 = (int)(1);
                                    break joinrecoveredValue762;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u25A5__u2554_((boolean)(((recoveredValue765 & 1) != 0)));
                                 int recoveredValue766 = recoveredValue487 + (1);
                                 int recoveredValue767 = (int)(recoveredValue766);
                                 java.util.Iterator recoveredValue768 = (java.util.Iterator)(recoveredValue485);
                                 recoveredValue487 = recoveredValue767;
                                 recoveredValue488 = recoveredValue768;
                                 continue looprecoveredValue489;
                                 }
                                 case 3: {
                                 com.spire.presentation.packages.sprfrs recoveredValue769 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                 int recoveredValue770 = ((com.spire.presentation.packages.sprfrs)(recoveredValue769)).spr_u2540_();
                                 int recoveredValue771 = recoveredValue770;
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2588__u2553_((long)(1L));
                                 com.spire.presentation.packages.sprfrs recoveredValue772 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue771));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue772));
                                 com.spire.presentation.packages.sprybs recoveredValue773 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue774 = ((com.spire.presentation.packages.sprybs)(recoveredValue773)).spr_u2509__u2542_();
                                 int recoveredValue778;
                                 joinrecoveredValue775: {
                           if (recoveredValue774 == null) {
                                    recoveredValue778 = (int)(0);
                                    break joinrecoveredValue775;
                                 } else {
                                    recoveredValue778 = (int)(1);
                                    break joinrecoveredValue775;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u25A5__u2554_((boolean)(((recoveredValue778 & 1) != 0)));
                                 int recoveredValue779 = recoveredValue487 + (1);
                                 int recoveredValue780 = (int)(recoveredValue779);
                                 java.util.Iterator recoveredValue781 = (java.util.Iterator)(recoveredValue485);
                                 recoveredValue487 = recoveredValue780;
                                 recoveredValue488 = recoveredValue781;
                                 continue looprecoveredValue489;
                                 }
                                 case 4: {
                                 com.spire.presentation.packages.sprfrs recoveredValue782 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                 int recoveredValue783 = ((com.spire.presentation.packages.sprfrs)(recoveredValue782)).spr_u2540_();
                                 int recoveredValue784 = recoveredValue783;
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2588__u2553_((long)(2L));
                                 com.spire.presentation.packages.sprfrs recoveredValue785 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue784));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue785));
                                 com.spire.presentation.packages.sprybs recoveredValue786 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue787 = ((com.spire.presentation.packages.sprybs)(recoveredValue786)).spr_u2509__u2542_();
                                 int recoveredValue791;
                                 joinrecoveredValue788: {
                           if (recoveredValue787 == null) {
                                    recoveredValue791 = (int)(0);
                                    break joinrecoveredValue788;
                                 } else {
                                    recoveredValue791 = (int)(1);
                                    break joinrecoveredValue788;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u25A5__u2554_((boolean)(((recoveredValue791 & 1) != 0)));
                                 int recoveredValue792 = recoveredValue487 + (1);
                                 int recoveredValue793 = (int)(recoveredValue792);
                                 java.util.Iterator recoveredValue794 = (java.util.Iterator)(recoveredValue485);
                                 recoveredValue487 = recoveredValue793;
                                 recoveredValue488 = recoveredValue794;
                                 continue looprecoveredValue489;
                                 }
                                 case 5: {
                                 com.spire.presentation.packages.sprfrs recoveredValue795 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                 int recoveredValue796 = ((com.spire.presentation.packages.sprfrs)(recoveredValue795)).spr_u2540_();
                                 int recoveredValue797 = recoveredValue796;
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2588__u2553_((long)(3L));
                                 com.spire.presentation.packages.sprfrs recoveredValue798 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue797));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue798));
                                 com.spire.presentation.packages.sprybs recoveredValue799 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue800 = ((com.spire.presentation.packages.sprybs)(recoveredValue799)).spr_u2509__u2542_();
                                 int recoveredValue804;
                                 joinrecoveredValue801: {
                           if (recoveredValue800 == null) {
                                    recoveredValue804 = (int)(0);
                                    break joinrecoveredValue801;
                                 } else {
                                    recoveredValue804 = (int)(1);
                                    break joinrecoveredValue801;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u25A5__u2554_((boolean)(((recoveredValue804 & 1) != 0)));
                                 int recoveredValue805 = recoveredValue487 + (1);
                                 int recoveredValue806 = (int)(recoveredValue805);
                                 java.util.Iterator recoveredValue807 = (java.util.Iterator)(recoveredValue485);
                                 recoveredValue487 = recoveredValue806;
                                 recoveredValue488 = recoveredValue807;
                                 continue looprecoveredValue489;
                                 }
                                 case 6: {
                                 com.spire.presentation.packages.sprfrs recoveredValue808 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                 int recoveredValue809 = ((com.spire.presentation.packages.sprfrs)(recoveredValue808)).spr_u2540_();
                                 int recoveredValue810 = recoveredValue809;
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2588__u2553_((long)(4L));
                                 com.spire.presentation.packages.sprfrs recoveredValue811 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue810));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue811));
                                 com.spire.presentation.packages.sprybs recoveredValue812 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue813 = ((com.spire.presentation.packages.sprybs)(recoveredValue812)).spr_u2509__u2542_();
                                 int recoveredValue817;
                                 joinrecoveredValue814: {
                           if (recoveredValue813 == null) {
                                    recoveredValue817 = (int)(0);
                                    break joinrecoveredValue814;
                                 } else {
                                    recoveredValue817 = (int)(1);
                                    break joinrecoveredValue814;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u25A5__u2554_((boolean)(((recoveredValue817 & 1) != 0)));
                                 int recoveredValue818 = recoveredValue487 + (1);
                                 int recoveredValue819 = (int)(recoveredValue818);
                                 java.util.Iterator recoveredValue820 = (java.util.Iterator)(recoveredValue485);
                                 recoveredValue487 = recoveredValue819;
                                 recoveredValue488 = recoveredValue820;
                                 continue looprecoveredValue489;
                                 }
                                 case 7: {
                                 com.spire.presentation.packages.sprfrs recoveredValue821 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                 int recoveredValue822 = ((com.spire.presentation.packages.sprfrs)(recoveredValue821)).spr_u2540_();
                                 int recoveredValue823 = recoveredValue822;
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2588__u2553_((long)(5L));
                                 com.spire.presentation.packages.sprfrs recoveredValue824 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue823));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue824));
                                 com.spire.presentation.packages.sprybs recoveredValue825 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue826 = ((com.spire.presentation.packages.sprybs)(recoveredValue825)).spr_u2509__u2542_();
                                 int recoveredValue830;
                                 joinrecoveredValue827: {
                           if (recoveredValue826 == null) {
                                    recoveredValue830 = (int)(0);
                                    break joinrecoveredValue827;
                                 } else {
                                    recoveredValue830 = (int)(1);
                                    break joinrecoveredValue827;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u25A5__u2554_((boolean)(((recoveredValue830 & 1) != 0)));
                                 int recoveredValue831 = recoveredValue487 + (1);
                                 int recoveredValue832 = (int)(recoveredValue831);
                                 java.util.Iterator recoveredValue833 = (java.util.Iterator)(recoveredValue485);
                                 recoveredValue487 = recoveredValue832;
                                 recoveredValue488 = recoveredValue833;
                                 continue looprecoveredValue489;
                                 }
                                 default: {
                                 com.spire.presentation.packages.sprfrs recoveredValue834 = com.spire.presentation.packages.sprfrs.spr_u251E__u2556_((int)(recoveredValue733));
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue834));
                                 com.spire.presentation.packages.sprybs recoveredValue835 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue494)).spr_u00A7__u253A_();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue836 = ((com.spire.presentation.packages.sprybs)(recoveredValue835)).spr_u2509__u2542_();
                                 int recoveredValue840;
                                 joinrecoveredValue837: {
                           if (recoveredValue836 == null) {
                                    recoveredValue840 = (int)(0);
                                    break joinrecoveredValue837;
                                 } else {
                                    recoveredValue840 = (int)(1);
                                    break joinrecoveredValue837;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue702)).spr_u25A5__u2554_((boolean)(((recoveredValue840 & 1) != 0)));
                                 int recoveredValue841 = recoveredValue487 + (1);
                                 int recoveredValue842 = (int)(recoveredValue841);
                                 java.util.Iterator recoveredValue843 = (java.util.Iterator)(recoveredValue485);
                                 recoveredValue487 = recoveredValue842;
                                 recoveredValue488 = recoveredValue843;
                                 continue looprecoveredValue489;
                                 }
                              }
                           } else {
                              int recoveredValue844 = (int)(recoveredValue487);
                              java.util.Iterator recoveredValue845 = (java.util.Iterator)(recoveredValue485);
                              recoveredValue487 = recoveredValue844;
                              recoveredValue488 = recoveredValue845;
                              continue looprecoveredValue489;
                           }
                        } else {
                           int recoveredValue846 = (int)(recoveredValue487);
                           java.util.Iterator recoveredValue847 = (java.util.Iterator)(recoveredValue485);
                           recoveredValue487 = recoveredValue846;
                           recoveredValue488 = recoveredValue847;
                           continue looprecoveredValue489;
                        }
                     }
                  }
               }
            }
         }
         }
         com.spire.presentation.packages.sprzru recoveredValue849 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
         com.spire.presentation.packages.sprgvx[] recoveredValue850 = ((com.spire.presentation.packages.sprzru)(recoveredValue849)).spr_u2587__u254B_();
         int recoveredValue851 = recoveredValue850.length;
         joinrecoveredValue852: {
   if (recoveredValue851 != 0) {
            
            break joinrecoveredValue852;
         } else {
            com.spire.presentation.packages.sprgpt recoveredValue854 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u00AC__u2551_();
            ((com.spire.presentation.packages.sprgpt)(recoveredValue854)).spr_u2023__u2551_((com.spire.presentation.packages.sprzru)(null));
            
            break joinrecoveredValue852;
         }
         }
         com.spire.presentation.collections.AnimationEffectCollection recoveredValue856 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getMainSequence();
         com.spire.presentation.packages.sprcwr recoveredValue857 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue856)).spr_u00A7__u253A_();
         com.spire.presentation.packages.sprwvn recoveredValue858 = ((com.spire.presentation.packages.sprcwr)(recoveredValue857)).spr_u2023__u2542_();
         java.util.Iterator recoveredValue859 = ((java.lang.Iterable)(recoveredValue858)).iterator();
         java.util.Iterator recoveredValue860 = recoveredValue859;
         java.util.Iterator recoveredValue861 = (java.util.Iterator)(recoveredValue859);
         looprecoveredValue862: while (true) {
            boolean recoveredValue863 = ((java.util.Iterator)(recoveredValue861)).hasNext();
            if ((recoveredValue863 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprely.spr_u2326__u2585_((com.spire.presentation.drawing.animation.TimeLine)(arg0), (com.spire.presentation.ShapeCollection)(arg1), (com.spire.presentation.packages.sprjht)(recoveredValue38), (com.spire.presentation.packages.spryvx)(arg3));
               return;
            } else {
               java.lang.Object recoveredValue864 = ((java.util.Iterator)(recoveredValue860)).next();
               com.spire.presentation.packages.sprgvx recoveredValue865 = (com.spire.presentation.packages.sprgvx)((java.lang.Object)(recoveredValue864));
               com.spire.presentation.packages.sprgvx recoveredValue866 = recoveredValue865;
               com.spire.presentation.packages.sprely.spr_u2021__u2585_((com.spire.presentation.packages.sprgvx)(recoveredValue866), (com.spire.presentation.packages.sprjht)(recoveredValue38));
               java.util.Iterator recoveredValue867 = (java.util.Iterator)(recoveredValue860);
               recoveredValue861 = recoveredValue867;
               continue looprecoveredValue862;
            }
         }
      }
   }

   static {
      spr_u2031_.add("par");
      spr_u2031_.add("seq");
      spr_u2031_.add("excl");
      spr_u2031_.add("audio");
      spr_u2031_.add("video");
   }

   private static void spr_u2021__u2585_(com.spire.presentation.packages.sprgvx arg0, com.spire.presentation.packages.sprjht arg1) throws java.lang.Exception {
      java.lang.String recoveredValue0 = "video";
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprgvx)(arg0)).spr_u232D__uFEFF__u2014_();
      boolean recoveredValue2 = ((java.lang.String)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(recoveredValue2));
      com.spire.presentation.packages.sprvzs recoveredValue3 = ((com.spire.presentation.packages.sprgvx)(arg0)).spr_u2514__u2022_();
      java.lang.Class recoveredValue4 = com.spire.presentation.packages.sprlkt.class;
      java.lang.Object recoveredValue5 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue3), (java.lang.Class)(recoveredValue4));
      com.spire.presentation.packages.sprlkt recoveredValue6 = (com.spire.presentation.packages.sprlkt)((java.lang.Object)(recoveredValue5));
      com.spire.presentation.packages.sprlkt recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprrxs recoveredValue8 = ((com.spire.presentation.packages.sprjht)(arg1)).spr_u203B__u2554_();
      java.lang.String recoveredValue9 = "video";
      com.spire.presentation.packages.sprgvx recoveredValue10 = ((com.spire.presentation.packages.sprrxs)(recoveredValue8)).spr_u25A7__u2506_((java.lang.String)(recoveredValue9));
      com.spire.presentation.packages.sprvzs recoveredValue11 = ((com.spire.presentation.packages.sprgvx)(recoveredValue10)).spr_u2514__u2022_();
      com.spire.presentation.packages.sprlkt recoveredValue12 = (com.spire.presentation.packages.sprlkt)((java.lang.Object)(recoveredValue11));
      com.spire.presentation.packages.sprlkt recoveredValue13 = recoveredValue12;
      if (recoveredValue7 == null) {
         com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
         com.spire.presentation.packages.sprhht recoveredValue14 = ((com.spire.presentation.packages.sprlkt)(recoveredValue13)).spr_u252A__u2553_();
         com.spire.presentation.packages.sprset recoveredValue15 = ((com.spire.presentation.packages.sprhht)(recoveredValue14)).spr_u2541__u2555_();
         com.spire.presentation.packages.spreet recoveredValue16 = ((com.spire.presentation.packages.sprset)(recoveredValue15)).spr_u2595__u2554_();
         com.spire.presentation.packages.sprhht recoveredValue17 = ((com.spire.presentation.packages.sprlkt)(recoveredValue7)).spr_u252A__u2553_();
         com.spire.presentation.packages.sprset recoveredValue18 = ((com.spire.presentation.packages.sprhht)(recoveredValue17)).spr_u2541__u2555_();
         com.spire.presentation.packages.spryft recoveredValue19 = ((com.spire.presentation.packages.sprset)(recoveredValue18)).spr_u2158__u2554_();
         ((com.spire.presentation.packages.spreet)(recoveredValue16)).spr_u201C__u2555_((com.spire.presentation.packages.spryft)(recoveredValue19));
         com.spire.presentation.packages.sprhht recoveredValue20 = ((com.spire.presentation.packages.sprlkt)(recoveredValue13)).spr_u252A__u2553_();
         com.spire.presentation.packages.sprvet recoveredValue21 = ((com.spire.presentation.packages.sprhht)(recoveredValue20)).spr_u2579__u2554_();
         com.spire.presentation.packages.sprhht recoveredValue22 = ((com.spire.presentation.packages.sprlkt)(recoveredValue7)).spr_u252A__u2553_();
         com.spire.presentation.packages.sprvet recoveredValue23 = ((com.spire.presentation.packages.sprhht)(recoveredValue22)).spr_u2579__u2554_();
         com.spire.presentation.packages.sprgvx recoveredValue24 = ((com.spire.presentation.packages.sprvet)(recoveredValue23)).spr_u2504__u21C7_();
         ((com.spire.presentation.packages.sprvet)(recoveredValue21)).spr_u2046__u2554_((com.spire.presentation.packages.sprgvx)(recoveredValue24));
         return;
      } else {
         com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprhht recoveredValue25 = ((com.spire.presentation.packages.sprlkt)(recoveredValue13)).spr_u252A__u2553_();
         com.spire.presentation.packages.sprset recoveredValue26 = ((com.spire.presentation.packages.sprhht)(recoveredValue25)).spr_u2541__u2555_();
         com.spire.presentation.packages.spreet recoveredValue27 = ((com.spire.presentation.packages.sprset)(recoveredValue26)).spr_u2595__u2554_();
         com.spire.presentation.packages.sprhht recoveredValue28 = ((com.spire.presentation.packages.sprlkt)(recoveredValue7)).spr_u252A__u2553_();
         com.spire.presentation.packages.sprset recoveredValue29 = ((com.spire.presentation.packages.sprhht)(recoveredValue28)).spr_u2541__u2555_();
         com.spire.presentation.packages.spryft recoveredValue30 = ((com.spire.presentation.packages.sprset)(recoveredValue29)).spr_u2158__u2554_();
         ((com.spire.presentation.packages.spreet)(recoveredValue27)).spr_u201C__u2555_((com.spire.presentation.packages.spryft)(recoveredValue30));
         com.spire.presentation.packages.sprhht recoveredValue31 = ((com.spire.presentation.packages.sprlkt)(recoveredValue13)).spr_u252A__u2553_();
         com.spire.presentation.packages.sprvet recoveredValue32 = ((com.spire.presentation.packages.sprhht)(recoveredValue31)).spr_u2579__u2554_();
         com.spire.presentation.packages.sprhht recoveredValue33 = ((com.spire.presentation.packages.sprlkt)(recoveredValue7)).spr_u252A__u2553_();
         com.spire.presentation.packages.sprvet recoveredValue34 = ((com.spire.presentation.packages.sprhht)(recoveredValue33)).spr_u2579__u2554_();
         com.spire.presentation.packages.sprgvx recoveredValue35 = ((com.spire.presentation.packages.sprvet)(recoveredValue34)).spr_u2504__u21C7_();
         ((com.spire.presentation.packages.sprvet)(recoveredValue32)).spr_u2046__u2554_((com.spire.presentation.packages.sprgvx)(recoveredValue35));
         return;
      }
   }

   private static void spr_u2326__u2585_(com.spire.presentation.drawing.animation.TimeLine arg0, com.spire.presentation.ShapeCollection arg1, com.spire.presentation.packages.sprjht arg2, com.spire.presentation.packages.spryvx arg3) throws java.lang.Exception {
      if (!(arg1 != null)) {
         return;
      }
      com.spire.presentation.collections.AnimationEffectCollection recoveredValue0 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getMainSequence();
      com.spire.presentation.packages.sprcwr recoveredValue1 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue0)).spr_u00A7__u253A_();
      com.spire.presentation.packages.sprwvn recoveredValue2 = ((com.spire.presentation.packages.sprcwr)(recoveredValue1)).spr_u2023__u2542_();
      com.spire.presentation.packages.sprwvn recoveredValue3 = recoveredValue2;
      java.util.Iterator recoveredValue4 = ((java.lang.Iterable)(arg1)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Iterator)(recoveredValue5)).next();
            com.spire.presentation.IShape recoveredValue9 = (com.spire.presentation.IShape)((java.lang.Object)(recoveredValue8));
            java.lang.Class recoveredValue10 = com.spire.presentation.packages.sprzwba.class;
            java.lang.Object recoveredValue11 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue9), (java.lang.Class)(recoveredValue10));
            com.spire.presentation.packages.sprzwba recoveredValue12 = (com.spire.presentation.packages.sprzwba)((java.lang.Object)(recoveredValue11));
            com.spire.presentation.packages.sprzwba recoveredValue13 = recoveredValue12;
            if (recoveredValue12 == null) {
               continue looprecoveredValue6;
            } else {
               int recoveredValue14 = 0;
               int recoveredValue15 = 0;
               int recoveredValue16 = (int)(recoveredValue14);
               int recoveredValue17 = (int)(recoveredValue15);
               int recoveredValue18 = (int)(0);
               looprecoveredValue19: while (true) {
                  int recoveredValue20 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).size();
                  if (recoveredValue18 >= recoveredValue20) {
                     if (recoveredValue16 != 0) {
                        continue looprecoveredValue6;
                     } else {
                        com.spire.presentation.packages.sprely.spr_u2505__u2585_((com.spire.presentation.packages.sprzwba)(recoveredValue13), (com.spire.presentation.packages.sprjht)(arg2), (com.spire.presentation.packages.spryvx)(arg3));
                        continue looprecoveredValue6;
                     }
                  } else {
                     java.lang.Object recoveredValue21 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).get((int)(recoveredValue17));
                     com.spire.presentation.packages.sprgvx recoveredValue22 = (com.spire.presentation.packages.sprgvx)((java.lang.Object)(recoveredValue21));
                     com.spire.presentation.packages.sprvzs recoveredValue23 = ((com.spire.presentation.packages.sprgvx)(recoveredValue22)).spr_u2514__u2022_();
                     java.lang.Class recoveredValue24 = com.spire.presentation.packages.sprlkt.class;
                     java.lang.Object recoveredValue25 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue23), (java.lang.Class)(recoveredValue24));
                     com.spire.presentation.packages.sprlkt recoveredValue26 = (com.spire.presentation.packages.sprlkt)((java.lang.Object)(recoveredValue25));
                     com.spire.presentation.packages.sprlkt recoveredValue27 = recoveredValue26;
                     int recoveredValue32;
                     joinrecoveredValue28: {
               if (recoveredValue26 != null) {
                        recoveredValue32 = (int)(recoveredValue16);
                        break joinrecoveredValue28;
                     } else {
                        int recoveredValue30 = 0;
                        recoveredValue32 = (int)(recoveredValue30);
                        break joinrecoveredValue28;
                     }
                     }
                     com.spire.presentation.packages.sprhht recoveredValue33 = ((com.spire.presentation.packages.sprlkt)(recoveredValue27)).spr_u252A__u2553_();
                     com.spire.presentation.packages.sprvet recoveredValue34 = ((com.spire.presentation.packages.sprhht)(recoveredValue33)).spr_u2579__u2554_();
                     com.spire.presentation.packages.sprgvx recoveredValue35 = ((com.spire.presentation.packages.sprvet)(recoveredValue34)).spr_u2504__u21C7_();
                     com.spire.presentation.packages.sprvzs recoveredValue36 = ((com.spire.presentation.packages.sprgvx)(recoveredValue35)).spr_u2514__u2022_();
                     java.lang.Class recoveredValue37 = com.spire.presentation.packages.sprsct.class;
                     java.lang.Object recoveredValue38 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue36), (java.lang.Class)(recoveredValue37));
                     com.spire.presentation.packages.sprsct recoveredValue39 = (com.spire.presentation.packages.sprsct)((java.lang.Object)(recoveredValue38));
                     com.spire.presentation.packages.sprsct recoveredValue40 = recoveredValue39;
                     int recoveredValue45;
                     joinrecoveredValue41: {
               if (recoveredValue39 != null) {
                        recoveredValue45 = (int)(recoveredValue32);
                        break joinrecoveredValue41;
                     } else {
                        int recoveredValue43 = 0;
                        recoveredValue45 = (int)(recoveredValue43);
                        break joinrecoveredValue41;
                     }
                     }
                     java.lang.String recoveredValue46 = ((com.spire.presentation.packages.sprsct)(recoveredValue40)).spr_u25CD__u2555_();
                     long recoveredValue47 = com.spire.presentation.packages.spruwga.spr_u222B__u21A1__uFEFF__u2014_((java.lang.String)(recoveredValue46));
                     long recoveredValue48 = ((com.spire.presentation.packages.sprzwba)(recoveredValue13)).spr_u2120__u253E_();
                     int recoveredValue49 = (recoveredValue47 > recoveredValue48 ? 1 : recoveredValue47 == recoveredValue48 ? 0 : -1);
                     if (recoveredValue49 != 0) {
                        com.spire.presentation.packages.sprgvx[] recoveredValue50 = ((com.spire.presentation.packages.sprjht)(arg2)).spr_u250A__u2555_();
                        com.spire.presentation.packages.sprgvx[] recoveredValue51 = recoveredValue50;
                        int recoveredValue52 = recoveredValue50.length;
                        int recoveredValue53 = recoveredValue52;
                        int recoveredValue54 = 0;
                        int recoveredValue55 = (int)(recoveredValue45);
                        int recoveredValue56 = (int)(recoveredValue54);
                        int recoveredValue57 = (int)(0);
                        looprecoveredValue58: while (true) {
                           if (recoveredValue57 >= recoveredValue53) {
                              int recoveredValue59 = recoveredValue17 + (1);
                              int recoveredValue60 = 0;
                              int recoveredValue61 = (int)(recoveredValue60);
                              int recoveredValue62 = (int)(recoveredValue59);
                              int recoveredValue63 = (int)(recoveredValue59);
                              recoveredValue16 = recoveredValue61;
                              recoveredValue17 = recoveredValue62;
                              recoveredValue18 = recoveredValue63;
                              continue looprecoveredValue19;
                           } else {
                              com.spire.presentation.packages.sprgvx recoveredValue64 = recoveredValue51[recoveredValue56];
                              com.spire.presentation.packages.sprvzs recoveredValue65 = ((com.spire.presentation.packages.sprgvx)(recoveredValue64)).spr_u2514__u2022_();
                              java.lang.Class recoveredValue66 = com.spire.presentation.packages.sprlkt.class;
                              java.lang.Object recoveredValue67 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue65), (java.lang.Class)(recoveredValue66));
                              com.spire.presentation.packages.sprlkt recoveredValue68 = (com.spire.presentation.packages.sprlkt)((java.lang.Object)(recoveredValue67));
                              com.spire.presentation.packages.sprlkt recoveredValue69 = recoveredValue68;
                              if (recoveredValue68 == null) {
                                 int recoveredValue70 = recoveredValue56 + (1);
                                 int recoveredValue71 = (int)(recoveredValue55);
                                 int recoveredValue72 = (int)(recoveredValue70);
                                 int recoveredValue73 = (int)(recoveredValue70);
                                 recoveredValue55 = recoveredValue71;
                                 recoveredValue56 = recoveredValue72;
                                 recoveredValue57 = recoveredValue73;
                                 continue looprecoveredValue58;
                              } else {
                                 java.lang.String recoveredValue74 = ((com.spire.presentation.packages.sprsct)(recoveredValue40)).spr_u25CD__u2555_();
                                 boolean recoveredValue75 = com.spire.presentation.packages.sprely.spr_u252E__u2584_((com.spire.presentation.packages.sprlkt)(recoveredValue69), (java.lang.String)(recoveredValue74));
                                 boolean recoveredValue76 = recoveredValue75;
                                 if ((recoveredValue75 ? 1 : 0) == 0) {
                                    int recoveredValue77 = recoveredValue56 + (1);
                                    int recoveredValue78 = (int)((recoveredValue76 ? 1 : 0));
                                    int recoveredValue79 = (int)(recoveredValue77);
                                    int recoveredValue80 = (int)(recoveredValue77);
                                    recoveredValue55 = recoveredValue78;
                                    recoveredValue56 = recoveredValue79;
                                    recoveredValue57 = recoveredValue80;
                                    continue looprecoveredValue58;
                                 } else {
                                    int recoveredValue81 = recoveredValue17 + (1);
                                    int recoveredValue82 = 0;
                                    int recoveredValue83 = (int)(recoveredValue82);
                                    int recoveredValue84 = (int)(recoveredValue81);
                                    int recoveredValue85 = (int)(recoveredValue81);
                                    recoveredValue16 = recoveredValue83;
                                    recoveredValue17 = recoveredValue84;
                                    recoveredValue18 = recoveredValue85;
                                    continue looprecoveredValue19;
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue86 = 1;
                        if (1 != 0) {
                           continue looprecoveredValue6;
                        } else {
                           com.spire.presentation.packages.sprely.spr_u2505__u2585_((com.spire.presentation.packages.sprzwba)(recoveredValue13), (com.spire.presentation.packages.sprjht)(arg2), (com.spire.presentation.packages.spryvx)(arg3));
                           continue looprecoveredValue6;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean spr_u252E__u2584_(com.spire.presentation.packages.sprlkt arg0, java.lang.String arg1) {
      if (arg0 == null) {
         com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
         com.spire.presentation.packages.sprhht recoveredValue0 = ((com.spire.presentation.packages.sprlkt)(arg0)).spr_u252A__u2553_();
         if (!(recoveredValue0 != null)) {
            return ((0 & 1) != 0);
         }
         com.spire.presentation.packages.sprhht recoveredValue1 = ((com.spire.presentation.packages.sprlkt)(arg0)).spr_u252A__u2553_();
         com.spire.presentation.packages.sprvet recoveredValue2 = ((com.spire.presentation.packages.sprhht)(recoveredValue1)).spr_u2579__u2554_();
         com.spire.presentation.packages.sprvet recoveredValue3 = recoveredValue2;
         if (!(recoveredValue2 != null)) {
            return ((0 & 1) != 0);
         }
         com.spire.presentation.packages.sprgvx recoveredValue4 = ((com.spire.presentation.packages.sprvet)(recoveredValue3)).spr_u2504__u21C7_();
         if (!(recoveredValue4 != null)) {
            return ((0 & 1) != 0);
         }
         com.spire.presentation.packages.sprgvx recoveredValue5 = ((com.spire.presentation.packages.sprvet)(recoveredValue3)).spr_u2504__u21C7_();
         com.spire.presentation.packages.sprvzs recoveredValue6 = ((com.spire.presentation.packages.sprgvx)(recoveredValue5)).spr_u2514__u2022_();
         java.lang.Class recoveredValue7 = com.spire.presentation.packages.sprsct.class;
         java.lang.Object recoveredValue8 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue6), (java.lang.Class)(recoveredValue7));
         com.spire.presentation.packages.sprsct recoveredValue9 = (com.spire.presentation.packages.sprsct)((java.lang.Object)(recoveredValue8));
         com.spire.presentation.packages.sprsct recoveredValue10 = recoveredValue9;
         if (!(recoveredValue9 != null)) {
            return ((0 & 1) != 0);
         }
         java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprsct)(recoveredValue10)).spr_u25CD__u2555_();
         boolean recoveredValue12 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue11), (java.lang.String)(arg1));
         return recoveredValue12;
      } else {
         com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprhht recoveredValue13 = ((com.spire.presentation.packages.sprlkt)(arg0)).spr_u252A__u2553_();
         if (!(recoveredValue13 != null)) {
            return ((0 & 1) != 0);
         }
         com.spire.presentation.packages.sprhht recoveredValue14 = ((com.spire.presentation.packages.sprlkt)(arg0)).spr_u252A__u2553_();
         com.spire.presentation.packages.sprvet recoveredValue15 = ((com.spire.presentation.packages.sprhht)(recoveredValue14)).spr_u2579__u2554_();
         com.spire.presentation.packages.sprvet recoveredValue16 = recoveredValue15;
         if (!(recoveredValue15 != null)) {
            return ((0 & 1) != 0);
         }
         com.spire.presentation.packages.sprgvx recoveredValue17 = ((com.spire.presentation.packages.sprvet)(recoveredValue16)).spr_u2504__u21C7_();
         if (!(recoveredValue17 != null)) {
            return ((0 & 1) != 0);
         }
         com.spire.presentation.packages.sprgvx recoveredValue18 = ((com.spire.presentation.packages.sprvet)(recoveredValue16)).spr_u2504__u21C7_();
         com.spire.presentation.packages.sprvzs recoveredValue19 = ((com.spire.presentation.packages.sprgvx)(recoveredValue18)).spr_u2514__u2022_();
         java.lang.Class recoveredValue20 = com.spire.presentation.packages.sprsct.class;
         java.lang.Object recoveredValue21 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue19), (java.lang.Class)(recoveredValue20));
         com.spire.presentation.packages.sprsct recoveredValue22 = (com.spire.presentation.packages.sprsct)((java.lang.Object)(recoveredValue21));
         com.spire.presentation.packages.sprsct recoveredValue23 = recoveredValue22;
         if (!(recoveredValue22 != null)) {
            return ((0 & 1) != 0);
         }
         java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprsct)(recoveredValue23)).spr_u25CD__u2555_();
         boolean recoveredValue25 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue24), (java.lang.String)(arg1));
         return recoveredValue25;
      }
   }

   private static void spr_u2586__u2584_(com.spire.presentation.drawing.animation.TextAnimation arg0, int arg1) throws java.lang.Exception {
      com.spire.presentation.packages.sprybs recoveredValue0 = ((com.spire.presentation.drawing.animation.TextAnimation)(arg0)).spr_u00A7__u253A_();
      com.spire.presentation.packages.sprwvn recoveredValue1 = ((com.spire.presentation.packages.sprybs)(recoveredValue0)).spr_u253D__u2542_();
      java.util.Iterator recoveredValue2 = ((java.lang.Iterable)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      looprecoveredValue4: while (true) {
         java.util.Iterator recoveredValue5 = (java.util.Iterator)(recoveredValue3);
         looprecoveredValue6: while (true) {
            boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
            if ((recoveredValue7 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue8 = ((java.util.Iterator)(recoveredValue3)).next();
               com.spire.presentation.drawing.animation.AnimationEffect recoveredValue9 = (com.spire.presentation.drawing.animation.AnimationEffect)((java.lang.Object)(recoveredValue8));
               com.spire.presentation.drawing.animation.AnimationEffect recoveredValue10 = recoveredValue9;
               boolean recoveredValue11 = ((com.spire.presentation.drawing.animation.TextAnimation)(arg0)).spr_u2026_;
               if ((recoveredValue11 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprvcs recoveredValue12 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                  com.spire.presentation.packages.sprtjt recoveredValue13 = ((com.spire.presentation.packages.sprvcs)(recoveredValue12)).spr_u2159__u2541_();
                  com.spire.presentation.packages.sprset recoveredValue14 = ((com.spire.presentation.packages.sprtjt)(recoveredValue13)).spr_u2541__u2555_();
                  com.spire.presentation.packages.sprjht recoveredValue15 = ((com.spire.presentation.packages.sprset)(recoveredValue14)).spr_u2523__u2554_();
                  if (recoveredValue15 == null) {
                     continue looprecoveredValue4;
                  } else {
                     com.spire.presentation.packages.sprvcs recoveredValue16 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                     com.spire.presentation.packages.sprtjt recoveredValue17 = ((com.spire.presentation.packages.sprvcs)(recoveredValue16)).spr_u2159__u2541_();
                     com.spire.presentation.packages.sprset recoveredValue18 = ((com.spire.presentation.packages.sprtjt)(recoveredValue17)).spr_u2541__u2555_();
                     com.spire.presentation.packages.sprjht recoveredValue19 = ((com.spire.presentation.packages.sprset)(recoveredValue18)).spr_u2523__u2554_();
                     com.spire.presentation.packages.sprgvx[] recoveredValue20 = ((com.spire.presentation.packages.sprjht)(recoveredValue19)).spr_u250A__u2555_();
                     com.spire.presentation.packages.sprgvx[] recoveredValue21 = recoveredValue20;
                     int recoveredValue22 = recoveredValue20.length;
                     int recoveredValue23 = recoveredValue22;
                     int recoveredValue24 = 0;
                     int recoveredValue25 = (int)(recoveredValue24);
                     int recoveredValue26 = (int)(0);
                     looprecoveredValue27: while (true) {
                        if (recoveredValue26 >= recoveredValue23) {
                           continue looprecoveredValue4;
                        } else {
                           com.spire.presentation.packages.sprgvx recoveredValue28 = recoveredValue21[recoveredValue25];
                           com.spire.presentation.packages.sprybt recoveredValue29 = com.spire.presentation.packages.sprely.spr_u25A4__u2584_((com.spire.presentation.packages.sprgvx)(recoveredValue28));
                           com.spire.presentation.packages.sprybt recoveredValue30 = recoveredValue29;
                           joinrecoveredValue31: {
                     if (recoveredValue29 != null) {
                              com.spire.presentation.packages.sprvcs recoveredValue32 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                              boolean recoveredValue33 = ((com.spire.presentation.packages.sprvcs)(recoveredValue32)).spr_u232D__u2542_();
                              if ((recoveredValue33 ? 1 : 0) != 0) {
                                 
                                 break joinrecoveredValue31;
                              } else {
                                 com.spire.presentation.packages.sprvet recoveredValue35 = ((com.spire.presentation.packages.sprybt)(recoveredValue30)).spr_u2579__u2554_();
                                 com.spire.presentation.packages.sprgvx recoveredValue36 = ((com.spire.presentation.packages.sprvet)(recoveredValue35)).spr_u2504__u21C7_();
                                 com.spire.presentation.packages.sprvzs recoveredValue37 = ((com.spire.presentation.packages.sprgvx)(recoveredValue36)).spr_u2514__u2022_();
                                 java.lang.Class recoveredValue38 = com.spire.presentation.packages.sprsct.class;
                                 java.lang.Object recoveredValue39 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue37), (java.lang.Class)(recoveredValue38));
                                 com.spire.presentation.packages.sprsct recoveredValue40 = (com.spire.presentation.packages.sprsct)((java.lang.Object)(recoveredValue39));
                                 com.spire.presentation.packages.sprsct recoveredValue41 = recoveredValue40;
                                 if (recoveredValue40 != null) {
                                    com.spire.presentation.ParagraphEx recoveredValue42 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).getStartParagraph();
                                    if (recoveredValue42 == null) {
                                       com.spire.presentation.packages.sprvcs recoveredValue43 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                                       com.spire.presentation.packages.sprbau recoveredValue44 = ((com.spire.presentation.packages.sprvcs)(recoveredValue43)).spr_u250D__u2542_();
                                       if (recoveredValue44 == null) {
                                          
                                          break joinrecoveredValue31;
                                       } else {
                                          com.spire.presentation.packages.sprgvx recoveredValue46 = ((com.spire.presentation.packages.sprsct)(recoveredValue41)).spr_u201C__u2554_();
                                          if (recoveredValue46 != null) {
                                             
                                             break joinrecoveredValue31;
                                          } else {
                                             com.spire.presentation.packages.sprrxs recoveredValue48 = ((com.spire.presentation.packages.sprsct)(recoveredValue41)).spr_u2519__u2555_();
                                             java.lang.String recoveredValue49 = "txEl";
                                             com.spire.presentation.packages.sprgvx recoveredValue50 = ((com.spire.presentation.packages.sprrxs)(recoveredValue48)).spr_u25A7__u2506_((java.lang.String)(recoveredValue49));
                                             com.spire.presentation.packages.sprvzs recoveredValue51 = ((com.spire.presentation.packages.sprgvx)(recoveredValue50)).spr_u2514__u2022_();
                                             com.spire.presentation.packages.sprsft recoveredValue52 = (com.spire.presentation.packages.sprsft)((java.lang.Object)(recoveredValue51));
                                             com.spire.presentation.packages.sprsft recoveredValue53 = recoveredValue52;
                                             com.spire.presentation.packages.sprrxs recoveredValue54 = ((com.spire.presentation.packages.sprsft)(recoveredValue52)).spr_u2517__u2555_();
                                             java.lang.String recoveredValue55 = "charRg";
                                             com.spire.presentation.packages.sprgvx recoveredValue56 = ((com.spire.presentation.packages.sprrxs)(recoveredValue54)).spr_u25A7__u2506_((java.lang.String)(recoveredValue55));
                                             com.spire.presentation.packages.sprvzs recoveredValue57 = ((com.spire.presentation.packages.sprgvx)(recoveredValue56)).spr_u2514__u2022_();
                                             com.spire.presentation.packages.sprbau recoveredValue58 = (com.spire.presentation.packages.sprbau)((java.lang.Object)(recoveredValue57));
                                             com.spire.presentation.packages.sprbau recoveredValue59 = recoveredValue58;
                                             com.spire.presentation.packages.sprvcs recoveredValue60 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                                             com.spire.presentation.packages.sprbau recoveredValue61 = ((com.spire.presentation.packages.sprvcs)(recoveredValue60)).spr_u250D__u2542_();
                                             long recoveredValue62 = ((com.spire.presentation.packages.sprbau)(recoveredValue61)).spr_u2503__u254B_();
                                             ((com.spire.presentation.packages.sprbau)(recoveredValue59)).spr_u253B__u2550_((long)(recoveredValue62));
                                             com.spire.presentation.packages.sprvcs recoveredValue63 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                                             com.spire.presentation.packages.sprbau recoveredValue64 = ((com.spire.presentation.packages.sprvcs)(recoveredValue63)).spr_u250D__u2542_();
                                             long recoveredValue65 = ((com.spire.presentation.packages.sprbau)(recoveredValue64)).spr_u2503__uFE34_();
                                             ((com.spire.presentation.packages.sprbau)(recoveredValue59)).spr_u252A__u2550_((long)(recoveredValue65));
                                             
                                             break joinrecoveredValue31;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.ParagraphEx recoveredValue67 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).getEndParagraph();
                                       if (recoveredValue67 == null) {
                                          com.spire.presentation.packages.sprvcs recoveredValue68 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                                          com.spire.presentation.packages.sprbau recoveredValue69 = ((com.spire.presentation.packages.sprvcs)(recoveredValue68)).spr_u250D__u2542_();
                                          if (recoveredValue69 == null) {
                                             
                                             break joinrecoveredValue31;
                                          } else {
                                             com.spire.presentation.packages.sprgvx recoveredValue71 = ((com.spire.presentation.packages.sprsct)(recoveredValue41)).spr_u201C__u2554_();
                                             if (recoveredValue71 != null) {
                                                
                                                break joinrecoveredValue31;
                                             } else {
                                                com.spire.presentation.packages.sprrxs recoveredValue73 = ((com.spire.presentation.packages.sprsct)(recoveredValue41)).spr_u2519__u2555_();
                                                java.lang.String recoveredValue74 = "txEl";
                                                com.spire.presentation.packages.sprgvx recoveredValue75 = ((com.spire.presentation.packages.sprrxs)(recoveredValue73)).spr_u25A7__u2506_((java.lang.String)(recoveredValue74));
                                                com.spire.presentation.packages.sprvzs recoveredValue76 = ((com.spire.presentation.packages.sprgvx)(recoveredValue75)).spr_u2514__u2022_();
                                                com.spire.presentation.packages.sprsft recoveredValue77 = (com.spire.presentation.packages.sprsft)((java.lang.Object)(recoveredValue76));
                                                com.spire.presentation.packages.sprsft recoveredValue78 = recoveredValue77;
                                                com.spire.presentation.packages.sprrxs recoveredValue79 = ((com.spire.presentation.packages.sprsft)(recoveredValue77)).spr_u2517__u2555_();
                                                java.lang.String recoveredValue80 = "charRg";
                                                com.spire.presentation.packages.sprgvx recoveredValue81 = ((com.spire.presentation.packages.sprrxs)(recoveredValue79)).spr_u25A7__u2506_((java.lang.String)(recoveredValue80));
                                                com.spire.presentation.packages.sprvzs recoveredValue82 = ((com.spire.presentation.packages.sprgvx)(recoveredValue81)).spr_u2514__u2022_();
                                                com.spire.presentation.packages.sprbau recoveredValue83 = (com.spire.presentation.packages.sprbau)((java.lang.Object)(recoveredValue82));
                                                com.spire.presentation.packages.sprbau recoveredValue84 = recoveredValue83;
                                                com.spire.presentation.packages.sprvcs recoveredValue85 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                                                com.spire.presentation.packages.sprbau recoveredValue86 = ((com.spire.presentation.packages.sprvcs)(recoveredValue85)).spr_u250D__u2542_();
                                                long recoveredValue87 = ((com.spire.presentation.packages.sprbau)(recoveredValue86)).spr_u2503__u254B_();
                                                ((com.spire.presentation.packages.sprbau)(recoveredValue84)).spr_u253B__u2550_((long)(recoveredValue87));
                                                com.spire.presentation.packages.sprvcs recoveredValue88 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                                                com.spire.presentation.packages.sprbau recoveredValue89 = ((com.spire.presentation.packages.sprvcs)(recoveredValue88)).spr_u250D__u2542_();
                                                long recoveredValue90 = ((com.spire.presentation.packages.sprbau)(recoveredValue89)).spr_u2503__uFE34_();
                                                ((com.spire.presentation.packages.sprbau)(recoveredValue84)).spr_u252A__u2550_((long)(recoveredValue90));
                                                
                                                break joinrecoveredValue31;
                                             }
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprrxs recoveredValue92 = ((com.spire.presentation.packages.sprsct)(recoveredValue41)).spr_u2519__u2555_();
                                          java.lang.String recoveredValue93 = "txEl";
                                          com.spire.presentation.packages.sprgvx recoveredValue94 = ((com.spire.presentation.packages.sprrxs)(recoveredValue92)).spr_u25A7__u2506_((java.lang.String)(recoveredValue93));
                                          com.spire.presentation.packages.sprvzs recoveredValue95 = ((com.spire.presentation.packages.sprgvx)(recoveredValue94)).spr_u2514__u2022_();
                                          com.spire.presentation.packages.sprsft recoveredValue96 = (com.spire.presentation.packages.sprsft)((java.lang.Object)(recoveredValue95));
                                          com.spire.presentation.packages.sprsft recoveredValue97 = recoveredValue96;
                                          com.spire.presentation.packages.sprrxs recoveredValue98 = ((com.spire.presentation.packages.sprsft)(recoveredValue96)).spr_u2517__u2555_();
                                          java.lang.String recoveredValue99 = "pRg";
                                          com.spire.presentation.packages.sprgvx recoveredValue100 = ((com.spire.presentation.packages.sprrxs)(recoveredValue98)).spr_u25A7__u2506_((java.lang.String)(recoveredValue99));
                                          com.spire.presentation.packages.sprvzs recoveredValue101 = ((com.spire.presentation.packages.sprgvx)(recoveredValue100)).spr_u2514__u2022_();
                                          com.spire.presentation.packages.sprbau recoveredValue102 = (com.spire.presentation.packages.sprbau)((java.lang.Object)(recoveredValue101));
                                          com.spire.presentation.packages.sprbau recoveredValue103 = recoveredValue102;
                                          com.spire.presentation.ParagraphEx recoveredValue104 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).getStartParagraph();
                                          int recoveredValue105 = ((com.spire.presentation.ParagraphEx)(recoveredValue104)).spr_u2534__u2156_();
                                          long recoveredValue106 = (long)(recoveredValue105);
                                          ((com.spire.presentation.packages.sprbau)(recoveredValue103)).spr_u253B__u2550_((long)(recoveredValue106));
                                          com.spire.presentation.ParagraphEx recoveredValue107 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).getEndParagraph();
                                          int recoveredValue108 = ((com.spire.presentation.ParagraphEx)(recoveredValue107)).spr_u2534__u2156_();
                                          long recoveredValue109 = (long)(recoveredValue108);
                                          ((com.spire.presentation.packages.sprbau)(recoveredValue103)).spr_u252A__u2550_((long)(recoveredValue109));
                                          
                                          break joinrecoveredValue31;
                                       }
                                    }
                                 } else {
                                    
                                    break joinrecoveredValue31;
                                 }
                              }
                           } else {
                              
                              break joinrecoveredValue31;
                           }
                           }
                           int recoveredValue113 = recoveredValue25 + (1);
                           int recoveredValue114 = (int)(recoveredValue113);
                           int recoveredValue115 = (int)(recoveredValue113);
                           recoveredValue25 = recoveredValue114;
                           recoveredValue26 = recoveredValue115;
                           continue looprecoveredValue27;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprvcs recoveredValue116 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                  com.spire.presentation.packages.sprtjt recoveredValue117 = ((com.spire.presentation.packages.sprvcs)(recoveredValue116)).spr_u2159__u2541_();
                  com.spire.presentation.packages.sprset recoveredValue118 = ((com.spire.presentation.packages.sprtjt)(recoveredValue117)).spr_u2541__u2555_();
                  long recoveredValue119 = (long)(arg1);
                  ((com.spire.presentation.packages.sprset)(recoveredValue118)).spr_u2019__u2554_((long)(recoveredValue119));
                  com.spire.presentation.drawing.animation.ParagraphBuildType recoveredValue120 = ((com.spire.presentation.drawing.animation.TextAnimation)(arg0)).spr_u2018_;
                  com.spire.presentation.drawing.animation.ParagraphBuildType recoveredValue121 = com.spire.presentation.drawing.animation.ParagraphBuildType.WHOLE;
                  if (((java.lang.Object)(recoveredValue120)) != ((java.lang.Object)(recoveredValue121))) {
                     com.spire.presentation.packages.sprvcs recoveredValue122 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                     com.spire.presentation.packages.sprtjt recoveredValue123 = ((com.spire.presentation.packages.sprvcs)(recoveredValue122)).spr_u2159__u2541_();
                     com.spire.presentation.packages.sprset recoveredValue124 = ((com.spire.presentation.packages.sprtjt)(recoveredValue123)).spr_u2541__u2555_();
                     com.spire.presentation.packages.sprjht recoveredValue125 = ((com.spire.presentation.packages.sprset)(recoveredValue124)).spr_u2523__u2554_();
                     if (recoveredValue125 == null) {
                        continue looprecoveredValue4;
                     } else {
                        com.spire.presentation.packages.sprvcs recoveredValue126 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                        com.spire.presentation.packages.sprtjt recoveredValue127 = ((com.spire.presentation.packages.sprvcs)(recoveredValue126)).spr_u2159__u2541_();
                        com.spire.presentation.packages.sprset recoveredValue128 = ((com.spire.presentation.packages.sprtjt)(recoveredValue127)).spr_u2541__u2555_();
                        com.spire.presentation.packages.sprjht recoveredValue129 = ((com.spire.presentation.packages.sprset)(recoveredValue128)).spr_u2523__u2554_();
                        com.spire.presentation.packages.sprgvx[] recoveredValue130 = ((com.spire.presentation.packages.sprjht)(recoveredValue129)).spr_u250A__u2555_();
                        com.spire.presentation.packages.sprgvx[] recoveredValue131 = recoveredValue130;
                        int recoveredValue132 = recoveredValue130.length;
                        int recoveredValue133 = recoveredValue132;
                        int recoveredValue134 = 0;
                        int recoveredValue135 = (int)(recoveredValue134);
                        int recoveredValue136 = (int)(0);
                        looprecoveredValue137: while (true) {
                           if (recoveredValue136 >= recoveredValue133) {
                              continue looprecoveredValue4;
                           } else {
                              com.spire.presentation.packages.sprgvx recoveredValue138 = recoveredValue131[recoveredValue135];
                              com.spire.presentation.packages.sprybt recoveredValue139 = com.spire.presentation.packages.sprely.spr_u25A4__u2584_((com.spire.presentation.packages.sprgvx)(recoveredValue138));
                              com.spire.presentation.packages.sprybt recoveredValue140 = recoveredValue139;
                              joinrecoveredValue141: {
                        if (recoveredValue139 != null) {
                                 com.spire.presentation.packages.sprvcs recoveredValue142 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                                 boolean recoveredValue143 = ((com.spire.presentation.packages.sprvcs)(recoveredValue142)).spr_u232D__u2542_();
                                 if ((recoveredValue143 ? 1 : 0) != 0) {
                                    
                                    break joinrecoveredValue141;
                                 } else {
                                    com.spire.presentation.packages.sprvet recoveredValue145 = ((com.spire.presentation.packages.sprybt)(recoveredValue140)).spr_u2579__u2554_();
                                    com.spire.presentation.packages.sprgvx recoveredValue146 = ((com.spire.presentation.packages.sprvet)(recoveredValue145)).spr_u2504__u21C7_();
                                    com.spire.presentation.packages.sprvzs recoveredValue147 = ((com.spire.presentation.packages.sprgvx)(recoveredValue146)).spr_u2514__u2022_();
                                    java.lang.Class recoveredValue148 = com.spire.presentation.packages.sprsct.class;
                                    java.lang.Object recoveredValue149 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue147), (java.lang.Class)(recoveredValue148));
                                    com.spire.presentation.packages.sprsct recoveredValue150 = (com.spire.presentation.packages.sprsct)((java.lang.Object)(recoveredValue149));
                                    com.spire.presentation.packages.sprsct recoveredValue151 = recoveredValue150;
                                    if (recoveredValue150 != null) {
                                       com.spire.presentation.ParagraphEx recoveredValue152 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).getStartParagraph();
                                       if (recoveredValue152 == null) {
                                          com.spire.presentation.packages.sprvcs recoveredValue153 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                                          com.spire.presentation.packages.sprbau recoveredValue154 = ((com.spire.presentation.packages.sprvcs)(recoveredValue153)).spr_u250D__u2542_();
                                          if (recoveredValue154 == null) {
                                             
                                             break joinrecoveredValue141;
                                          } else {
                                             com.spire.presentation.packages.sprgvx recoveredValue156 = ((com.spire.presentation.packages.sprsct)(recoveredValue151)).spr_u201C__u2554_();
                                             if (recoveredValue156 != null) {
                                                
                                                break joinrecoveredValue141;
                                             } else {
                                                com.spire.presentation.packages.sprrxs recoveredValue158 = ((com.spire.presentation.packages.sprsct)(recoveredValue151)).spr_u2519__u2555_();
                                                java.lang.String recoveredValue159 = "txEl";
                                                com.spire.presentation.packages.sprgvx recoveredValue160 = ((com.spire.presentation.packages.sprrxs)(recoveredValue158)).spr_u25A7__u2506_((java.lang.String)(recoveredValue159));
                                                com.spire.presentation.packages.sprvzs recoveredValue161 = ((com.spire.presentation.packages.sprgvx)(recoveredValue160)).spr_u2514__u2022_();
                                                com.spire.presentation.packages.sprsft recoveredValue162 = (com.spire.presentation.packages.sprsft)((java.lang.Object)(recoveredValue161));
                                                com.spire.presentation.packages.sprsft recoveredValue163 = recoveredValue162;
                                                com.spire.presentation.packages.sprrxs recoveredValue164 = ((com.spire.presentation.packages.sprsft)(recoveredValue162)).spr_u2517__u2555_();
                                                java.lang.String recoveredValue165 = "charRg";
                                                com.spire.presentation.packages.sprgvx recoveredValue166 = ((com.spire.presentation.packages.sprrxs)(recoveredValue164)).spr_u25A7__u2506_((java.lang.String)(recoveredValue165));
                                                com.spire.presentation.packages.sprvzs recoveredValue167 = ((com.spire.presentation.packages.sprgvx)(recoveredValue166)).spr_u2514__u2022_();
                                                com.spire.presentation.packages.sprbau recoveredValue168 = (com.spire.presentation.packages.sprbau)((java.lang.Object)(recoveredValue167));
                                                com.spire.presentation.packages.sprbau recoveredValue169 = recoveredValue168;
                                                com.spire.presentation.packages.sprvcs recoveredValue170 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                                                com.spire.presentation.packages.sprbau recoveredValue171 = ((com.spire.presentation.packages.sprvcs)(recoveredValue170)).spr_u250D__u2542_();
                                                long recoveredValue172 = ((com.spire.presentation.packages.sprbau)(recoveredValue171)).spr_u2503__u254B_();
                                                ((com.spire.presentation.packages.sprbau)(recoveredValue169)).spr_u253B__u2550_((long)(recoveredValue172));
                                                com.spire.presentation.packages.sprvcs recoveredValue173 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                                                com.spire.presentation.packages.sprbau recoveredValue174 = ((com.spire.presentation.packages.sprvcs)(recoveredValue173)).spr_u250D__u2542_();
                                                long recoveredValue175 = ((com.spire.presentation.packages.sprbau)(recoveredValue174)).spr_u2503__uFE34_();
                                                ((com.spire.presentation.packages.sprbau)(recoveredValue169)).spr_u252A__u2550_((long)(recoveredValue175));
                                                
                                                break joinrecoveredValue141;
                                             }
                                          }
                                       } else {
                                          com.spire.presentation.ParagraphEx recoveredValue177 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).getEndParagraph();
                                          if (recoveredValue177 == null) {
                                             com.spire.presentation.packages.sprvcs recoveredValue178 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                                             com.spire.presentation.packages.sprbau recoveredValue179 = ((com.spire.presentation.packages.sprvcs)(recoveredValue178)).spr_u250D__u2542_();
                                             if (recoveredValue179 == null) {
                                                
                                                break joinrecoveredValue141;
                                             } else {
                                                com.spire.presentation.packages.sprgvx recoveredValue181 = ((com.spire.presentation.packages.sprsct)(recoveredValue151)).spr_u201C__u2554_();
                                                if (recoveredValue181 != null) {
                                                   
                                                   break joinrecoveredValue141;
                                                } else {
                                                   com.spire.presentation.packages.sprrxs recoveredValue183 = ((com.spire.presentation.packages.sprsct)(recoveredValue151)).spr_u2519__u2555_();
                                                   java.lang.String recoveredValue184 = "txEl";
                                                   com.spire.presentation.packages.sprgvx recoveredValue185 = ((com.spire.presentation.packages.sprrxs)(recoveredValue183)).spr_u25A7__u2506_((java.lang.String)(recoveredValue184));
                                                   com.spire.presentation.packages.sprvzs recoveredValue186 = ((com.spire.presentation.packages.sprgvx)(recoveredValue185)).spr_u2514__u2022_();
                                                   com.spire.presentation.packages.sprsft recoveredValue187 = (com.spire.presentation.packages.sprsft)((java.lang.Object)(recoveredValue186));
                                                   com.spire.presentation.packages.sprsft recoveredValue188 = recoveredValue187;
                                                   com.spire.presentation.packages.sprrxs recoveredValue189 = ((com.spire.presentation.packages.sprsft)(recoveredValue187)).spr_u2517__u2555_();
                                                   java.lang.String recoveredValue190 = "charRg";
                                                   com.spire.presentation.packages.sprgvx recoveredValue191 = ((com.spire.presentation.packages.sprrxs)(recoveredValue189)).spr_u25A7__u2506_((java.lang.String)(recoveredValue190));
                                                   com.spire.presentation.packages.sprvzs recoveredValue192 = ((com.spire.presentation.packages.sprgvx)(recoveredValue191)).spr_u2514__u2022_();
                                                   com.spire.presentation.packages.sprbau recoveredValue193 = (com.spire.presentation.packages.sprbau)((java.lang.Object)(recoveredValue192));
                                                   com.spire.presentation.packages.sprbau recoveredValue194 = recoveredValue193;
                                                   com.spire.presentation.packages.sprvcs recoveredValue195 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                                                   com.spire.presentation.packages.sprbau recoveredValue196 = ((com.spire.presentation.packages.sprvcs)(recoveredValue195)).spr_u250D__u2542_();
                                                   long recoveredValue197 = ((com.spire.presentation.packages.sprbau)(recoveredValue196)).spr_u2503__u254B_();
                                                   ((com.spire.presentation.packages.sprbau)(recoveredValue194)).spr_u253B__u2550_((long)(recoveredValue197));
                                                   com.spire.presentation.packages.sprvcs recoveredValue198 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).spr_u00A7__u253A_();
                                                   com.spire.presentation.packages.sprbau recoveredValue199 = ((com.spire.presentation.packages.sprvcs)(recoveredValue198)).spr_u250D__u2542_();
                                                   long recoveredValue200 = ((com.spire.presentation.packages.sprbau)(recoveredValue199)).spr_u2503__uFE34_();
                                                   ((com.spire.presentation.packages.sprbau)(recoveredValue194)).spr_u252A__u2550_((long)(recoveredValue200));
                                                   
                                                   break joinrecoveredValue141;
                                                }
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprrxs recoveredValue202 = ((com.spire.presentation.packages.sprsct)(recoveredValue151)).spr_u2519__u2555_();
                                             java.lang.String recoveredValue203 = "txEl";
                                             com.spire.presentation.packages.sprgvx recoveredValue204 = ((com.spire.presentation.packages.sprrxs)(recoveredValue202)).spr_u25A7__u2506_((java.lang.String)(recoveredValue203));
                                             com.spire.presentation.packages.sprvzs recoveredValue205 = ((com.spire.presentation.packages.sprgvx)(recoveredValue204)).spr_u2514__u2022_();
                                             com.spire.presentation.packages.sprsft recoveredValue206 = (com.spire.presentation.packages.sprsft)((java.lang.Object)(recoveredValue205));
                                             com.spire.presentation.packages.sprsft recoveredValue207 = recoveredValue206;
                                             com.spire.presentation.packages.sprrxs recoveredValue208 = ((com.spire.presentation.packages.sprsft)(recoveredValue206)).spr_u2517__u2555_();
                                             java.lang.String recoveredValue209 = "pRg";
                                             com.spire.presentation.packages.sprgvx recoveredValue210 = ((com.spire.presentation.packages.sprrxs)(recoveredValue208)).spr_u25A7__u2506_((java.lang.String)(recoveredValue209));
                                             com.spire.presentation.packages.sprvzs recoveredValue211 = ((com.spire.presentation.packages.sprgvx)(recoveredValue210)).spr_u2514__u2022_();
                                             com.spire.presentation.packages.sprbau recoveredValue212 = (com.spire.presentation.packages.sprbau)((java.lang.Object)(recoveredValue211));
                                             com.spire.presentation.packages.sprbau recoveredValue213 = recoveredValue212;
                                             com.spire.presentation.ParagraphEx recoveredValue214 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).getStartParagraph();
                                             int recoveredValue215 = ((com.spire.presentation.ParagraphEx)(recoveredValue214)).spr_u2534__u2156_();
                                             long recoveredValue216 = (long)(recoveredValue215);
                                             ((com.spire.presentation.packages.sprbau)(recoveredValue213)).spr_u253B__u2550_((long)(recoveredValue216));
                                             com.spire.presentation.ParagraphEx recoveredValue217 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue10)).getEndParagraph();
                                             int recoveredValue218 = ((com.spire.presentation.ParagraphEx)(recoveredValue217)).spr_u2534__u2156_();
                                             long recoveredValue219 = (long)(recoveredValue218);
                                             ((com.spire.presentation.packages.sprbau)(recoveredValue213)).spr_u252A__u2550_((long)(recoveredValue219));
                                             
                                             break joinrecoveredValue141;
                                          }
                                       }
                                    } else {
                                       
                                       break joinrecoveredValue141;
                                    }
                                 }
                              } else {
                                 
                                 break joinrecoveredValue141;
                              }
                              }
                              int recoveredValue223 = recoveredValue135 + (1);
                              int recoveredValue224 = (int)(recoveredValue223);
                              int recoveredValue225 = (int)(recoveredValue223);
                              recoveredValue135 = recoveredValue224;
                              recoveredValue136 = recoveredValue225;
                              continue looprecoveredValue137;
                           }
                        }
                     }
                  } else {
                     java.util.Iterator recoveredValue226 = (java.util.Iterator)(recoveredValue3);
                     recoveredValue5 = recoveredValue226;
                     continue looprecoveredValue6;
                  }
               }
            }
         }
      }
   }


   public sprely() {
      super();
      return;
   }
}
