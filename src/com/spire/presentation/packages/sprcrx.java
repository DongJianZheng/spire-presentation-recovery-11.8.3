package com.spire.presentation.packages;

import com.spire.presentation.AudioVolumeType;
import com.spire.presentation.IShape;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeCollection;
import com.spire.presentation.collections.AnimationEffectCollection;
import com.spire.presentation.drawing.animation.AnimationEffect;
import com.spire.presentation.drawing.animation.ParagraphBuildType;
import com.spire.presentation.drawing.animation.TextAnimation;
import com.spire.presentation.drawing.animation.TimeLine;
import java.util.Iterator;

public class sprcrx {
   private static sprwvn spr_u201D_ = new sprwvn();
   private static final sprusca spr_u2031_;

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

   public static sprset spr_u251A__u2585_/* $VF was: spr┚▅ */(sprgvx sprgvx) {
      if (!spr_u2522__u2585_/* $VF was: spr┢▅ */(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         String s = sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("-m\bj\u0001{BtRrBf\u0011/\f`\u0016/\u0003c\u000e`\u0015j\u0006");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
         throw new IllegalArgumentException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      } else if ("par".equals(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgvx.spr_u2514__u2022_/* $VF was: spr└• */(), sprtjt.class).spr_u2541__u2555_/* $VF was: spr╁╕ */();
      } else if ("seq".equals(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgvx.spr_u2514__u2022_/* $VF was: spr└• */(), sprsat.class).spr_u2541__u2555_/* $VF was: spr╁╕ */();
      } else if ("excl".equals(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgvx.spr_u2514__u2022_/* $VF was: spr└• */(), sprbgt.class).spr_u2541__u2555_/* $VF was: spr╁╕ */();
      } else if ("audio".equals(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgvx.spr_u2514__u2022_/* $VF was: spr└• */(), sprdgt.class).spr_u252A__u2553_/* $VF was: spr┪╓ */().spr_u2541__u2555_/* $VF was: spr╁╕ */();
      } else if ("video".equals(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgvx.spr_u2514__u2022_/* $VF was: spr└• */(), sprlkt.class).spr_u252A__u2553_/* $VF was: spr┪╓ */().spr_u2541__u2555_/* $VF was: spr╁╕ */();
      } else {
         throw new IllegalStateException(sprjrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Bn{b6iycs'ffdbxs6nxdyienessiu~"));
      }
   }

   public static boolean spr_u2522__u2585_/* $VF was: spr┢▅ */(String s) {
      return spr_u201D_.contains(s);
   }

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

   public static float spr_u2536__u2585_/* $VF was: spr┶▅ */(String s) {
      if (s == null) {
         return Float.NaN;
      } else {
         return "indefinite".equals(s) ? Float.POSITIVE_INFINITY : (float)spruwga.spr_u25A9__u06E9__uFEFF__u2014_/* $VF was: spr▩۩﻿— */(s) / 1000.0F;
      }
   }

   public static String spr_u2588__u2584_/* $VF was: spr█▄ */(IShape ishape) {
      return spruwga.spr_u2023__u06E9__uFEFF__u2014_/* $VF was: spr‣۩﻿— */(
         ((Shape)ishape).spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u2120__u253E_/* $VF was: spr℠┾ */() == 0L
            ? ((Shape)ishape).spr_u2120__u253E_/* $VF was: spr℠┾ */()
            : ((Shape)ishape).spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u2120__u253E_/* $VF was: spr℠┾ */()
      );
   }

   static {
      spr_u201D_.add("par");
      spr_u201D_.add("seq");
      spr_u201D_.add("excl");
      spr_u201D_.add("audio");
      spr_u201D_.add("video");
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "bldP";
      astring[1] = "bldDgm";
      astring[2] = "bldOleChart";
      astring[3] = "bldGraphic";
      spr_u2031_ = new sprusca(astring);
   }

   public static void spr_u2505__u2585_/* $VF was: spr┅▅ */(sprzwba sprzwba, sprjht sprjht, spryvx spryvx) throws Exception {
      if (sprzwba == null) {
         throw new NullPointerException(sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u000bk\u0007`$}\u0003b\u0007"));
      }

      if (spryvx.spr_u2534__u2584_/* $VF was: spr┴▄ */().spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprzwba)) {
         sprlkt sprlkt = (sprlkt)sprjht.spr_u203B__u2554_/* $VF was: spr※╔ */().spr_u25A7__u2506_/* $VF was: spr▧┆ */("video").spr_u2514__u2022_/* $VF was: spr└• */();
         sprlkt.spr_u252A__u2553_/* $VF was: spr┪╓ */().spr_u2593__u2553_/* $VF was: spr▓╓ */(spr_u2159__u2584_/* $VF was: spr⅙▄ */(sprzwba.getVolume()) * 100.0F);
         spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
               sprlkt.spr_u252A__u2553_/* $VF was: spr┪╓ */()
                  .spr_u2579__u2554_/* $VF was: spr╹╔ */()
                  .spr_u2527__u2555_/* $VF was: spr┧╕ */()
                  .spr_u25A7__u2506_/* $VF was: spr▧┆ */("spTgt")
                  .spr_u2514__u2022_/* $VF was: spr└• */(),
               sprsct.class
            )
            .spr_u2580__u2555_/* $VF was: spr▀╕ */(spruwga.spr_u2023__u06E9__uFEFF__u2014_/* $VF was: spr‣۩﻿— */((Long)spryvx.spr_u2534__u2584_/* $VF was: spr┴▄ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(sprzwba)));
      }
   }

   public static void spr_u250E__u2584_/* $VF was: spr┎▄ */(sprumt sprumt, sprsuja sprsuja) {
      spraft a = sprumt.spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */();
      a.spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      a.spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_());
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
      java.lang.String recoveredValue25 = com.spire.presentation.packages.sprcrx.spr_u2591__u2539_((float)(java.lang.Float.intBitsToFloat(2139095040)));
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
      int recoveredValue53 = (int)(recoveredValue49);
      java.util.Iterator recoveredValue54 = (java.util.Iterator)(recoveredValue51);
      looprecoveredValue55: while (true) {
         boolean recoveredValue56 = ((java.util.Iterator)(recoveredValue54)).hasNext();
         if ((recoveredValue56 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprzru recoveredValue57 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
            com.spire.presentation.packages.sprzru recoveredValue58 = recoveredValue57;
            com.spire.presentation.packages.sprgpt recoveredValue59 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u00AC__u2551_();
            ((com.spire.presentation.packages.sprgpt)(recoveredValue59)).spr_u2023__u2551_((com.spire.presentation.packages.sprzru)(null));
            com.spire.presentation.packages.sprdtt recoveredValue60 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2242__u2551_();
            com.spire.presentation.packages.sprzru recoveredValue61 = ((com.spire.presentation.packages.sprdtt)(recoveredValue60)).spr_u322F__u20E0__u00AE_();
            if (recoveredValue58 == null) {
               int recoveredValue62 = 0;
               com.spire.presentation.collections.TextAnimationCollection recoveredValue63 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getTextAnimations();
               java.util.Iterator recoveredValue64 = ((java.lang.Iterable)(recoveredValue63)).iterator();
               java.util.Iterator recoveredValue65 = recoveredValue64;
               int recoveredValue66 = (int)(recoveredValue62);
               java.util.Iterator recoveredValue67 = (java.util.Iterator)(recoveredValue64);
               looprecoveredValue68: while (true) {
                  boolean recoveredValue69 = ((java.util.Iterator)(recoveredValue67)).hasNext();
                  if ((recoveredValue69 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprzru recoveredValue70 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                     com.spire.presentation.packages.sprgvx[] recoveredValue71 = ((com.spire.presentation.packages.sprzru)(recoveredValue70)).spr_u2587__u254B_();
                     int recoveredValue72 = recoveredValue71.length;
                     joinrecoveredValue73: {
               if (recoveredValue72 != 0) {
                        
                        break joinrecoveredValue73;
                     } else {
                        com.spire.presentation.packages.sprgpt recoveredValue75 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u00AC__u2551_();
                        ((com.spire.presentation.packages.sprgpt)(recoveredValue75)).spr_u2023__u2551_((com.spire.presentation.packages.sprzru)(null));
                        
                        break joinrecoveredValue73;
                     }
                     }
                     com.spire.presentation.collections.AnimationEffectCollection recoveredValue77 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getMainSequence();
                     com.spire.presentation.packages.sprcwr recoveredValue78 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue77)).spr_u00A7__u253A_();
                     com.spire.presentation.packages.sprwvn recoveredValue79 = ((com.spire.presentation.packages.sprcwr)(recoveredValue78)).spr_u2023__u2542_();
                     java.util.Iterator recoveredValue80 = ((java.lang.Iterable)(recoveredValue79)).iterator();
                     java.util.Iterator recoveredValue81 = recoveredValue80;
                     java.util.Iterator recoveredValue82 = (java.util.Iterator)(recoveredValue80);
                     looprecoveredValue83: while (true) {
                        boolean recoveredValue84 = ((java.util.Iterator)(recoveredValue82)).hasNext();
                        if ((recoveredValue84 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprcrx.spr_u2326__u2585_((com.spire.presentation.drawing.animation.TimeLine)(arg0), (com.spire.presentation.ShapeCollection)(arg1), (com.spire.presentation.packages.sprjht)(recoveredValue38), (com.spire.presentation.packages.spryvx)(arg3));
                           return;
                        } else {
                           java.lang.Object recoveredValue85 = ((java.util.Iterator)(recoveredValue81)).next();
                           com.spire.presentation.packages.sprgvx recoveredValue86 = (com.spire.presentation.packages.sprgvx)((java.lang.Object)(recoveredValue85));
                           com.spire.presentation.packages.sprgvx recoveredValue87 = recoveredValue86;
                           com.spire.presentation.packages.sprcrx.spr_u2021__u2585_((com.spire.presentation.packages.sprgvx)(recoveredValue87), (com.spire.presentation.packages.sprjht)(recoveredValue38));
                           java.util.Iterator recoveredValue88 = (java.util.Iterator)(recoveredValue81);
                           recoveredValue82 = recoveredValue88;
                           continue looprecoveredValue83;
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue89 = ((java.util.Iterator)(recoveredValue65)).next();
                     com.spire.presentation.drawing.animation.TextAnimation recoveredValue90 = (com.spire.presentation.drawing.animation.TextAnimation)((java.lang.Object)(recoveredValue89));
                     com.spire.presentation.drawing.animation.TextAnimation recoveredValue91 = recoveredValue90;
                     int recoveredValue92 = 0;
                     com.spire.presentation.packages.sprybs recoveredValue93 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                     com.spire.presentation.packages.sprwvn recoveredValue94 = ((com.spire.presentation.packages.sprybs)(recoveredValue93)).spr_u253D__u2542_();
                     java.util.Iterator recoveredValue95 = ((java.lang.Iterable)(recoveredValue94)).iterator();
                     java.util.Iterator recoveredValue96 = recoveredValue95;
                     int recoveredValue97 = (int)(recoveredValue92);
                     looprecoveredValue98: while (true) {
                        boolean recoveredValue99 = ((java.util.Iterator)(recoveredValue96)).hasNext();
                        if ((recoveredValue99 ? 1 : 0) == 0) {
                           if (recoveredValue97 == 0) {
                              com.spire.presentation.packages.sprcrx.spr_u2586__u2584_((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91), (int)(recoveredValue66));
                              boolean recoveredValue100 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u2026_;
                              if ((recoveredValue100 ? 1 : 0) == 0) {
                                 com.spire.presentation.packages.sprzru recoveredValue101 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                                 if (!(recoveredValue101 != null)) {
                                    com.spire.presentation.packages.sprcqq recoveredValue105 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprjrj.spr_u2156__u201C_((java.lang.String)(("Fxn{fbnyi6ecnzc6k\u007ftb'\u007ft6iys6nxnbnwk\u007f}sc"))))));
                                    throw recoveredValue105;
                                 }
                                 com.spire.presentation.packages.sprzru recoveredValue106 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                                 com.spire.presentation.packages.sprrxs recoveredValue107 = ((com.spire.presentation.packages.sprzru)(recoveredValue106)).spr_u2528__u2578_();
                                 java.lang.String recoveredValue108 = "bldP";
                                 com.spire.presentation.packages.sprgvx recoveredValue109 = ((com.spire.presentation.packages.sprrxs)(recoveredValue107)).spr_u25A7__u2506_((java.lang.String)(recoveredValue108));
                                 com.spire.presentation.packages.sprvzs recoveredValue110 = ((com.spire.presentation.packages.sprgvx)(recoveredValue109)).spr_u2514__u2022_();
                                 com.spire.presentation.packages.sprept recoveredValue111 = (com.spire.presentation.packages.sprept)((java.lang.Object)(recoveredValue110));
                                 com.spire.presentation.packages.sprept recoveredValue112 = recoveredValue111;
                                 com.spire.presentation.packages.sprybs recoveredValue113 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                 com.spire.presentation.IShape recoveredValue114 = ((com.spire.presentation.packages.sprybs)(recoveredValue113)).spr_u2544__u253A_();
                                 joinrecoveredValue115: {
                           if (recoveredValue114 == null) {
                                    
                                    break joinrecoveredValue115;
                                 } else {
                                    com.spire.presentation.packages.sprybs recoveredValue117 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                    com.spire.presentation.IShape recoveredValue118 = ((com.spire.presentation.packages.sprybs)(recoveredValue117)).spr_u2544__u253A_();
                                    java.lang.String recoveredValue119 = com.spire.presentation.packages.sprcrx.spr_u2588__u2584_((com.spire.presentation.IShape)(recoveredValue118));
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2580__u2555_((java.lang.String)(recoveredValue119));
                                    
                                    break joinrecoveredValue115;
                                 }
                                 }
                                 long recoveredValue121 = (long)(recoveredValue66);
                                 ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2019__u2554_((long)(recoveredValue121));
                                 com.spire.presentation.packages.sprybs recoveredValue122 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                 com.spire.presentation.packages.sprwvn recoveredValue123 = ((com.spire.presentation.packages.sprybs)(recoveredValue122)).spr_u253D__u2542_();
                                 int recoveredValue124 = ((com.spire.presentation.packages.sprwvn)(recoveredValue123)).size();
                                 int recoveredValue128;
                                 joinrecoveredValue125: {
                           if (recoveredValue124 <= 1) {
                                    recoveredValue128 = (int)(0);
                                    break joinrecoveredValue125;
                                 } else {
                                    recoveredValue128 = (int)(1);
                                    break joinrecoveredValue125;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2587__u2555_((boolean)(((recoveredValue128 & 1) != 0)));
                                 com.spire.presentation.packages.sprybs recoveredValue129 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                 int recoveredValue130 = ((com.spire.presentation.packages.sprybs)(recoveredValue129)).spr_u2526__u2542_();
                                 java.lang.String recoveredValue138;
                                 joinrecoveredValue131: {
                           if (recoveredValue130 != -2147483648) {
                                    com.spire.presentation.packages.sprybs recoveredValue132 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                    int recoveredValue133 = ((com.spire.presentation.packages.sprybs)(recoveredValue132)).spr_u2526__u2542_();
                                    java.lang.String recoveredValue134 = java.lang.Integer.toString((int)(recoveredValue133));
                                    recoveredValue138 = (java.lang.String)(recoveredValue134);
                                    break joinrecoveredValue131;
                                 } else {
                                    java.lang.String recoveredValue136 = "indefinite";
                                    recoveredValue138 = (java.lang.String)(recoveredValue136);
                                    break joinrecoveredValue131;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u322E__u20DE__u2554_((java.lang.String)(recoveredValue138));
                                 com.spire.presentation.packages.sprybs recoveredValue139 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                 boolean recoveredValue140 = ((com.spire.presentation.packages.sprybs)(recoveredValue139)).spr_u233A__u2542_();
                                 ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2591__u2553_((boolean)(recoveredValue140));
                                 com.spire.presentation.packages.sprfrs recoveredValue141 = com.spire.presentation.packages.sprfrs.spr_u201D_;
                                 com.spire.presentation.packages.sprfrs recoveredValue142 = recoveredValue141;
                                 int[] recoveredValue143 = com.spire.presentation.packages.sprhmx.spr_u2031_;
                                 com.spire.presentation.drawing.animation.ParagraphBuildType recoveredValue144 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).getParagraphBuildType();
                                 int recoveredValue145 = ((com.spire.presentation.drawing.animation.ParagraphBuildType)(recoveredValue144)).ordinal();
                                 int recoveredValue146 = recoveredValue143[recoveredValue145];
                                 switch ((int)(recoveredValue146)) {
                                    case 1: {
                                    com.spire.presentation.packages.sprfrs recoveredValue147 = com.spire.presentation.packages.sprfrs.spr_u00B6_;
                                    com.spire.presentation.packages.sprfrs recoveredValue148 = (com.spire.presentation.packages.sprfrs)(recoveredValue142);
                                    com.spire.presentation.packages.sprfrs recoveredValue149 = (com.spire.presentation.packages.sprfrs)(recoveredValue147);
                                    looprecoveredValue150: while (true) {
                                       if (0 != 0) {
                                          com.spire.presentation.packages.sprfrs recoveredValue151 = (com.spire.presentation.packages.sprfrs)(recoveredValue148);
                                          com.spire.presentation.packages.sprfrs recoveredValue152 = (com.spire.presentation.packages.sprfrs)(recoveredValue149);
                                          recoveredValue148 = recoveredValue151;
                                          recoveredValue149 = recoveredValue152;
                                          continue looprecoveredValue150;
                                       } else {
                                          com.spire.presentation.packages.sprfrs recoveredValue153 = recoveredValue149;
                                          ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue153));
                                          com.spire.presentation.packages.sprybs recoveredValue154 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                          com.spire.presentation.drawing.animation.AnimationEffect recoveredValue155 = ((com.spire.presentation.packages.sprybs)(recoveredValue154)).spr_u2509__u2542_();
                                          int recoveredValue159;
                                          joinrecoveredValue156: {
                                    if (recoveredValue155 == null) {
                                             recoveredValue159 = (int)(0);
                                             break joinrecoveredValue156;
                                          } else {
                                             recoveredValue159 = (int)(1);
                                             break joinrecoveredValue156;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u25A5__u2554_((boolean)(((recoveredValue159 & 1) != 0)));
                                          int recoveredValue160 = recoveredValue66 + (1);
                                          int recoveredValue161 = (int)(recoveredValue160);
                                          java.util.Iterator recoveredValue162 = (java.util.Iterator)(recoveredValue65);
                                          recoveredValue66 = recoveredValue161;
                                          recoveredValue67 = recoveredValue162;
                                          continue looprecoveredValue68;
                                       }
                                    }
                                    }
                                    case 2: {
                                    com.spire.presentation.packages.sprfrs recoveredValue163 = com.spire.presentation.packages.sprfrs.spr_u2026_;
                                    com.spire.presentation.packages.sprfrs recoveredValue164 = recoveredValue163;
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue164));
                                    com.spire.presentation.packages.sprybs recoveredValue165 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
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
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u25A5__u2554_((boolean)(((recoveredValue170 & 1) != 0)));
                                    int recoveredValue171 = recoveredValue66 + (1);
                                    int recoveredValue172 = (int)(recoveredValue171);
                                    java.util.Iterator recoveredValue173 = (java.util.Iterator)(recoveredValue65);
                                    recoveredValue66 = recoveredValue172;
                                    recoveredValue67 = recoveredValue173;
                                    continue looprecoveredValue68;
                                    }
                                    case 3: {
                                    com.spire.presentation.packages.sprfrs recoveredValue174 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                    com.spire.presentation.packages.sprfrs recoveredValue175 = recoveredValue174;
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2588__u2553_((long)(1L));
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue175));
                                    com.spire.presentation.packages.sprybs recoveredValue176 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                    com.spire.presentation.drawing.animation.AnimationEffect recoveredValue177 = ((com.spire.presentation.packages.sprybs)(recoveredValue176)).spr_u2509__u2542_();
                                    int recoveredValue181;
                                    joinrecoveredValue178: {
                              if (recoveredValue177 == null) {
                                       recoveredValue181 = (int)(0);
                                       break joinrecoveredValue178;
                                    } else {
                                       recoveredValue181 = (int)(1);
                                       break joinrecoveredValue178;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u25A5__u2554_((boolean)(((recoveredValue181 & 1) != 0)));
                                    int recoveredValue182 = recoveredValue66 + (1);
                                    int recoveredValue183 = (int)(recoveredValue182);
                                    java.util.Iterator recoveredValue184 = (java.util.Iterator)(recoveredValue65);
                                    recoveredValue66 = recoveredValue183;
                                    recoveredValue67 = recoveredValue184;
                                    continue looprecoveredValue68;
                                    }
                                    case 4: {
                                    com.spire.presentation.packages.sprfrs recoveredValue185 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                    com.spire.presentation.packages.sprfrs recoveredValue186 = recoveredValue185;
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2588__u2553_((long)(2L));
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue186));
                                    com.spire.presentation.packages.sprybs recoveredValue187 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                    com.spire.presentation.drawing.animation.AnimationEffect recoveredValue188 = ((com.spire.presentation.packages.sprybs)(recoveredValue187)).spr_u2509__u2542_();
                                    int recoveredValue192;
                                    joinrecoveredValue189: {
                              if (recoveredValue188 == null) {
                                       recoveredValue192 = (int)(0);
                                       break joinrecoveredValue189;
                                    } else {
                                       recoveredValue192 = (int)(1);
                                       break joinrecoveredValue189;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u25A5__u2554_((boolean)(((recoveredValue192 & 1) != 0)));
                                    int recoveredValue193 = recoveredValue66 + (1);
                                    int recoveredValue194 = (int)(recoveredValue193);
                                    java.util.Iterator recoveredValue195 = (java.util.Iterator)(recoveredValue65);
                                    recoveredValue66 = recoveredValue194;
                                    recoveredValue67 = recoveredValue195;
                                    continue looprecoveredValue68;
                                    }
                                    case 5: {
                                    com.spire.presentation.packages.sprfrs recoveredValue196 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                    com.spire.presentation.packages.sprfrs recoveredValue197 = recoveredValue196;
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2588__u2553_((long)(3L));
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue197));
                                    com.spire.presentation.packages.sprybs recoveredValue198 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                    com.spire.presentation.drawing.animation.AnimationEffect recoveredValue199 = ((com.spire.presentation.packages.sprybs)(recoveredValue198)).spr_u2509__u2542_();
                                    int recoveredValue203;
                                    joinrecoveredValue200: {
                              if (recoveredValue199 == null) {
                                       recoveredValue203 = (int)(0);
                                       break joinrecoveredValue200;
                                    } else {
                                       recoveredValue203 = (int)(1);
                                       break joinrecoveredValue200;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u25A5__u2554_((boolean)(((recoveredValue203 & 1) != 0)));
                                    int recoveredValue204 = recoveredValue66 + (1);
                                    int recoveredValue205 = (int)(recoveredValue204);
                                    java.util.Iterator recoveredValue206 = (java.util.Iterator)(recoveredValue65);
                                    recoveredValue66 = recoveredValue205;
                                    recoveredValue67 = recoveredValue206;
                                    continue looprecoveredValue68;
                                    }
                                    case 6: {
                                    com.spire.presentation.packages.sprfrs recoveredValue207 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                    com.spire.presentation.packages.sprfrs recoveredValue208 = recoveredValue207;
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2588__u2553_((long)(4L));
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue208));
                                    com.spire.presentation.packages.sprybs recoveredValue209 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                    com.spire.presentation.drawing.animation.AnimationEffect recoveredValue210 = ((com.spire.presentation.packages.sprybs)(recoveredValue209)).spr_u2509__u2542_();
                                    int recoveredValue214;
                                    joinrecoveredValue211: {
                              if (recoveredValue210 == null) {
                                       recoveredValue214 = (int)(0);
                                       break joinrecoveredValue211;
                                    } else {
                                       recoveredValue214 = (int)(1);
                                       break joinrecoveredValue211;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u25A5__u2554_((boolean)(((recoveredValue214 & 1) != 0)));
                                    int recoveredValue215 = recoveredValue66 + (1);
                                    int recoveredValue216 = (int)(recoveredValue215);
                                    java.util.Iterator recoveredValue217 = (java.util.Iterator)(recoveredValue65);
                                    recoveredValue66 = recoveredValue216;
                                    recoveredValue67 = recoveredValue217;
                                    continue looprecoveredValue68;
                                    }
                                    case 7: {
                                    com.spire.presentation.packages.sprfrs recoveredValue218 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                    com.spire.presentation.packages.sprfrs recoveredValue219 = recoveredValue218;
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2588__u2553_((long)(5L));
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue219));
                                    com.spire.presentation.packages.sprybs recoveredValue220 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                    com.spire.presentation.drawing.animation.AnimationEffect recoveredValue221 = ((com.spire.presentation.packages.sprybs)(recoveredValue220)).spr_u2509__u2542_();
                                    int recoveredValue225;
                                    joinrecoveredValue222: {
                              if (recoveredValue221 == null) {
                                       recoveredValue225 = (int)(0);
                                       break joinrecoveredValue222;
                                    } else {
                                       recoveredValue225 = (int)(1);
                                       break joinrecoveredValue222;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u25A5__u2554_((boolean)(((recoveredValue225 & 1) != 0)));
                                    int recoveredValue226 = recoveredValue66 + (1);
                                    int recoveredValue227 = (int)(recoveredValue226);
                                    java.util.Iterator recoveredValue228 = (java.util.Iterator)(recoveredValue65);
                                    recoveredValue66 = recoveredValue227;
                                    recoveredValue67 = recoveredValue228;
                                    continue looprecoveredValue68;
                                    }
                                    default: {
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue142));
                                    com.spire.presentation.packages.sprybs recoveredValue229 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                    com.spire.presentation.drawing.animation.AnimationEffect recoveredValue230 = ((com.spire.presentation.packages.sprybs)(recoveredValue229)).spr_u2509__u2542_();
                                    int recoveredValue234;
                                    joinrecoveredValue231: {
                              if (recoveredValue230 == null) {
                                       recoveredValue234 = (int)(0);
                                       break joinrecoveredValue231;
                                    } else {
                                       recoveredValue234 = (int)(1);
                                       break joinrecoveredValue231;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprept)(recoveredValue112)).spr_u25A5__u2554_((boolean)(((recoveredValue234 & 1) != 0)));
                                    int recoveredValue235 = recoveredValue66 + (1);
                                    int recoveredValue236 = (int)(recoveredValue235);
                                    java.util.Iterator recoveredValue237 = (java.util.Iterator)(recoveredValue65);
                                    recoveredValue66 = recoveredValue236;
                                    recoveredValue67 = recoveredValue237;
                                    continue looprecoveredValue68;
                                    }
                                 }
                              } else {
                                 int recoveredValue238 = (int)(recoveredValue66);
                                 java.util.Iterator recoveredValue239 = (java.util.Iterator)(recoveredValue65);
                                 recoveredValue66 = recoveredValue238;
                                 recoveredValue67 = recoveredValue239;
                                 continue looprecoveredValue68;
                              }
                           } else {
                              int recoveredValue240 = (int)(recoveredValue66);
                              java.util.Iterator recoveredValue241 = (java.util.Iterator)(recoveredValue65);
                              recoveredValue66 = recoveredValue240;
                              recoveredValue67 = recoveredValue241;
                              continue looprecoveredValue68;
                           }
                        } else {
                           java.lang.Object recoveredValue242 = ((java.util.Iterator)(recoveredValue96)).next();
                           com.spire.presentation.drawing.animation.AnimationEffect recoveredValue243 = (com.spire.presentation.drawing.animation.AnimationEffect)((java.lang.Object)(recoveredValue242));
                           com.spire.presentation.drawing.animation.AnimationEffect recoveredValue244 = recoveredValue243;
                           com.spire.presentation.packages.sprvcs recoveredValue245 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue243)).spr_u00A7__u253A_();
                           com.spire.presentation.packages.sprtjt recoveredValue246 = ((com.spire.presentation.packages.sprvcs)(recoveredValue245)).spr_u2159__u2541_();
                           int recoveredValue250;
                           joinrecoveredValue247: {
                     if (recoveredValue246 != null) {
                              recoveredValue250 = (int)(0);
                              break joinrecoveredValue247;
                           } else {
                              recoveredValue250 = (int)(1);
                              break joinrecoveredValue247;
                           }
                           }
                           int recoveredValue251 = recoveredValue250;
                           int recoveredValue269;
                           joinrecoveredValue252: {
                     if (recoveredValue251 != 0) {
                              recoveredValue269 = (int)(recoveredValue251);
                              break joinrecoveredValue252;
                           } else {
                              com.spire.presentation.ParagraphEx recoveredValue254 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue244)).getStartParagraph();
                              if (recoveredValue254 == null) {
                                 recoveredValue269 = (int)(recoveredValue251);
                                 break joinrecoveredValue252;
                              } else {
                                 com.spire.presentation.ParagraphEx recoveredValue256 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue244)).getEndParagraph();
                                 if (recoveredValue256 == null) {
                                    recoveredValue269 = (int)(recoveredValue251);
                                    break joinrecoveredValue252;
                                 } else {
                                    com.spire.presentation.ParagraphEx recoveredValue258 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue244)).getStartParagraph();
                                    com.spire.presentation.collections.ParagraphCollection recoveredValue259 = ((com.spire.presentation.ParagraphEx)(recoveredValue258)).spr_u2594__u2156_();
                                    int recoveredValue266;
                                    joinrecoveredValue260: {
                              if (recoveredValue259 == null) {
                                       recoveredValue266 = (int)(1);
                                       break joinrecoveredValue260;
                                    } else {
                                       com.spire.presentation.ParagraphEx recoveredValue262 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue244)).getEndParagraph();
                                       com.spire.presentation.collections.ParagraphCollection recoveredValue263 = ((com.spire.presentation.ParagraphEx)(recoveredValue262)).spr_u2594__u2156_();
                                       if (recoveredValue263 != null) {
                                          recoveredValue266 = (int)(0);
                                          break joinrecoveredValue260;
                                       } else {
                                          recoveredValue266 = (int)(1);
                                          break joinrecoveredValue260;
                                       }
                                    }
                                    }
                                    int recoveredValue267 = recoveredValue266;
                                    recoveredValue269 = (int)(recoveredValue267);
                                    break joinrecoveredValue252;
                                 }
                              }
                           }
                           }
                           if (recoveredValue269 == 0) {
                              int recoveredValue270 = (int)(recoveredValue269);
                              recoveredValue97 = recoveredValue270;
                              continue looprecoveredValue98;
                           } else {
                              if (recoveredValue269 == 0) {
                                 com.spire.presentation.packages.sprcrx.spr_u2586__u2584_((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91), (int)(recoveredValue66));
                                 boolean recoveredValue271 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u2026_;
                                 if ((recoveredValue271 ? 1 : 0) == 0) {
                                    com.spire.presentation.packages.sprzru recoveredValue272 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                                    if (!(recoveredValue272 != null)) {
                                       com.spire.presentation.packages.sprcqq recoveredValue276 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprjrj.spr_u2156__u201C_((java.lang.String)(("Fxn{fbnyi6ecnzc6k\u007ftb'\u007ft6iys6nxnbnwk\u007f}sc"))))));
                                       throw recoveredValue276;
                                    }
                                    com.spire.presentation.packages.sprzru recoveredValue277 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                                    com.spire.presentation.packages.sprrxs recoveredValue278 = ((com.spire.presentation.packages.sprzru)(recoveredValue277)).spr_u2528__u2578_();
                                    java.lang.String recoveredValue279 = "bldP";
                                    com.spire.presentation.packages.sprgvx recoveredValue280 = ((com.spire.presentation.packages.sprrxs)(recoveredValue278)).spr_u25A7__u2506_((java.lang.String)(recoveredValue279));
                                    com.spire.presentation.packages.sprvzs recoveredValue281 = ((com.spire.presentation.packages.sprgvx)(recoveredValue280)).spr_u2514__u2022_();
                                    com.spire.presentation.packages.sprept recoveredValue282 = (com.spire.presentation.packages.sprept)((java.lang.Object)(recoveredValue281));
                                    com.spire.presentation.packages.sprept recoveredValue283 = recoveredValue282;
                                    com.spire.presentation.packages.sprybs recoveredValue284 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                    com.spire.presentation.IShape recoveredValue285 = ((com.spire.presentation.packages.sprybs)(recoveredValue284)).spr_u2544__u253A_();
                                    joinrecoveredValue286: {
                              if (recoveredValue285 == null) {
                                       
                                       break joinrecoveredValue286;
                                    } else {
                                       com.spire.presentation.packages.sprybs recoveredValue288 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                       com.spire.presentation.IShape recoveredValue289 = ((com.spire.presentation.packages.sprybs)(recoveredValue288)).spr_u2544__u253A_();
                                       java.lang.String recoveredValue290 = com.spire.presentation.packages.sprcrx.spr_u2588__u2584_((com.spire.presentation.IShape)(recoveredValue289));
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2580__u2555_((java.lang.String)(recoveredValue290));
                                       
                                       break joinrecoveredValue286;
                                    }
                                    }
                                    long recoveredValue292 = (long)(recoveredValue66);
                                    ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2019__u2554_((long)(recoveredValue292));
                                    com.spire.presentation.packages.sprybs recoveredValue293 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                    com.spire.presentation.packages.sprwvn recoveredValue294 = ((com.spire.presentation.packages.sprybs)(recoveredValue293)).spr_u253D__u2542_();
                                    int recoveredValue295 = ((com.spire.presentation.packages.sprwvn)(recoveredValue294)).size();
                                    int recoveredValue299;
                                    joinrecoveredValue296: {
                              if (recoveredValue295 <= 1) {
                                       recoveredValue299 = (int)(0);
                                       break joinrecoveredValue296;
                                    } else {
                                       recoveredValue299 = (int)(1);
                                       break joinrecoveredValue296;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2587__u2555_((boolean)(((recoveredValue299 & 1) != 0)));
                                    com.spire.presentation.packages.sprybs recoveredValue300 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                    int recoveredValue301 = ((com.spire.presentation.packages.sprybs)(recoveredValue300)).spr_u2526__u2542_();
                                    java.lang.String recoveredValue309;
                                    joinrecoveredValue302: {
                              if (recoveredValue301 != -2147483648) {
                                       com.spire.presentation.packages.sprybs recoveredValue303 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                       int recoveredValue304 = ((com.spire.presentation.packages.sprybs)(recoveredValue303)).spr_u2526__u2542_();
                                       java.lang.String recoveredValue305 = java.lang.Integer.toString((int)(recoveredValue304));
                                       recoveredValue309 = (java.lang.String)(recoveredValue305);
                                       break joinrecoveredValue302;
                                    } else {
                                       java.lang.String recoveredValue307 = "indefinite";
                                       recoveredValue309 = (java.lang.String)(recoveredValue307);
                                       break joinrecoveredValue302;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u322E__u20DE__u2554_((java.lang.String)(recoveredValue309));
                                    com.spire.presentation.packages.sprybs recoveredValue310 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                    boolean recoveredValue311 = ((com.spire.presentation.packages.sprybs)(recoveredValue310)).spr_u233A__u2542_();
                                    ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2591__u2553_((boolean)(recoveredValue311));
                                    com.spire.presentation.packages.sprfrs recoveredValue312 = com.spire.presentation.packages.sprfrs.spr_u201D_;
                                    com.spire.presentation.packages.sprfrs recoveredValue313 = recoveredValue312;
                                    int[] recoveredValue314 = com.spire.presentation.packages.sprhmx.spr_u2031_;
                                    com.spire.presentation.drawing.animation.ParagraphBuildType recoveredValue315 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).getParagraphBuildType();
                                    int recoveredValue316 = ((com.spire.presentation.drawing.animation.ParagraphBuildType)(recoveredValue315)).ordinal();
                                    int recoveredValue317 = recoveredValue314[recoveredValue316];
                                    switch ((int)(recoveredValue317)) {
                                       case 1: {
                                       com.spire.presentation.packages.sprfrs recoveredValue318 = com.spire.presentation.packages.sprfrs.spr_u00B6_;
                                       com.spire.presentation.packages.sprfrs recoveredValue319 = (com.spire.presentation.packages.sprfrs)(recoveredValue313);
                                       com.spire.presentation.packages.sprfrs recoveredValue320 = (com.spire.presentation.packages.sprfrs)(recoveredValue318);
                                       looprecoveredValue321: while (true) {
                                          if (0 != 0) {
                                             com.spire.presentation.packages.sprfrs recoveredValue322 = (com.spire.presentation.packages.sprfrs)(recoveredValue319);
                                             com.spire.presentation.packages.sprfrs recoveredValue323 = (com.spire.presentation.packages.sprfrs)(recoveredValue320);
                                             recoveredValue319 = recoveredValue322;
                                             recoveredValue320 = recoveredValue323;
                                             continue looprecoveredValue321;
                                          } else {
                                             com.spire.presentation.packages.sprfrs recoveredValue324 = recoveredValue320;
                                             ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue324));
                                             com.spire.presentation.packages.sprybs recoveredValue325 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                             com.spire.presentation.drawing.animation.AnimationEffect recoveredValue326 = ((com.spire.presentation.packages.sprybs)(recoveredValue325)).spr_u2509__u2542_();
                                             int recoveredValue330;
                                             joinrecoveredValue327: {
                                       if (recoveredValue326 == null) {
                                                recoveredValue330 = (int)(0);
                                                break joinrecoveredValue327;
                                             } else {
                                                recoveredValue330 = (int)(1);
                                                break joinrecoveredValue327;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u25A5__u2554_((boolean)(((recoveredValue330 & 1) != 0)));
                                             int recoveredValue331 = recoveredValue66 + (1);
                                             int recoveredValue332 = (int)(recoveredValue331);
                                             java.util.Iterator recoveredValue333 = (java.util.Iterator)(recoveredValue65);
                                             recoveredValue66 = recoveredValue332;
                                             recoveredValue67 = recoveredValue333;
                                             continue looprecoveredValue68;
                                          }
                                       }
                                       }
                                       case 2: {
                                       com.spire.presentation.packages.sprfrs recoveredValue334 = com.spire.presentation.packages.sprfrs.spr_u2026_;
                                       com.spire.presentation.packages.sprfrs recoveredValue335 = recoveredValue334;
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue335));
                                       com.spire.presentation.packages.sprybs recoveredValue336 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                       com.spire.presentation.drawing.animation.AnimationEffect recoveredValue337 = ((com.spire.presentation.packages.sprybs)(recoveredValue336)).spr_u2509__u2542_();
                                       int recoveredValue341;
                                       joinrecoveredValue338: {
                                 if (recoveredValue337 == null) {
                                          recoveredValue341 = (int)(0);
                                          break joinrecoveredValue338;
                                       } else {
                                          recoveredValue341 = (int)(1);
                                          break joinrecoveredValue338;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u25A5__u2554_((boolean)(((recoveredValue341 & 1) != 0)));
                                       int recoveredValue342 = recoveredValue66 + (1);
                                       int recoveredValue343 = (int)(recoveredValue342);
                                       java.util.Iterator recoveredValue344 = (java.util.Iterator)(recoveredValue65);
                                       recoveredValue66 = recoveredValue343;
                                       recoveredValue67 = recoveredValue344;
                                       continue looprecoveredValue68;
                                       }
                                       case 3: {
                                       com.spire.presentation.packages.sprfrs recoveredValue345 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                       com.spire.presentation.packages.sprfrs recoveredValue346 = recoveredValue345;
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2588__u2553_((long)(1L));
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue346));
                                       com.spire.presentation.packages.sprybs recoveredValue347 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                       com.spire.presentation.drawing.animation.AnimationEffect recoveredValue348 = ((com.spire.presentation.packages.sprybs)(recoveredValue347)).spr_u2509__u2542_();
                                       int recoveredValue352;
                                       joinrecoveredValue349: {
                                 if (recoveredValue348 == null) {
                                          recoveredValue352 = (int)(0);
                                          break joinrecoveredValue349;
                                       } else {
                                          recoveredValue352 = (int)(1);
                                          break joinrecoveredValue349;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u25A5__u2554_((boolean)(((recoveredValue352 & 1) != 0)));
                                       int recoveredValue353 = recoveredValue66 + (1);
                                       int recoveredValue354 = (int)(recoveredValue353);
                                       java.util.Iterator recoveredValue355 = (java.util.Iterator)(recoveredValue65);
                                       recoveredValue66 = recoveredValue354;
                                       recoveredValue67 = recoveredValue355;
                                       continue looprecoveredValue68;
                                       }
                                       case 4: {
                                       com.spire.presentation.packages.sprfrs recoveredValue356 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                       com.spire.presentation.packages.sprfrs recoveredValue357 = recoveredValue356;
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2588__u2553_((long)(2L));
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue357));
                                       com.spire.presentation.packages.sprybs recoveredValue358 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                       com.spire.presentation.drawing.animation.AnimationEffect recoveredValue359 = ((com.spire.presentation.packages.sprybs)(recoveredValue358)).spr_u2509__u2542_();
                                       int recoveredValue363;
                                       joinrecoveredValue360: {
                                 if (recoveredValue359 == null) {
                                          recoveredValue363 = (int)(0);
                                          break joinrecoveredValue360;
                                       } else {
                                          recoveredValue363 = (int)(1);
                                          break joinrecoveredValue360;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u25A5__u2554_((boolean)(((recoveredValue363 & 1) != 0)));
                                       int recoveredValue364 = recoveredValue66 + (1);
                                       int recoveredValue365 = (int)(recoveredValue364);
                                       java.util.Iterator recoveredValue366 = (java.util.Iterator)(recoveredValue65);
                                       recoveredValue66 = recoveredValue365;
                                       recoveredValue67 = recoveredValue366;
                                       continue looprecoveredValue68;
                                       }
                                       case 5: {
                                       com.spire.presentation.packages.sprfrs recoveredValue367 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                       com.spire.presentation.packages.sprfrs recoveredValue368 = recoveredValue367;
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2588__u2553_((long)(3L));
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue368));
                                       com.spire.presentation.packages.sprybs recoveredValue369 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                       com.spire.presentation.drawing.animation.AnimationEffect recoveredValue370 = ((com.spire.presentation.packages.sprybs)(recoveredValue369)).spr_u2509__u2542_();
                                       int recoveredValue374;
                                       joinrecoveredValue371: {
                                 if (recoveredValue370 == null) {
                                          recoveredValue374 = (int)(0);
                                          break joinrecoveredValue371;
                                       } else {
                                          recoveredValue374 = (int)(1);
                                          break joinrecoveredValue371;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u25A5__u2554_((boolean)(((recoveredValue374 & 1) != 0)));
                                       int recoveredValue375 = recoveredValue66 + (1);
                                       int recoveredValue376 = (int)(recoveredValue375);
                                       java.util.Iterator recoveredValue377 = (java.util.Iterator)(recoveredValue65);
                                       recoveredValue66 = recoveredValue376;
                                       recoveredValue67 = recoveredValue377;
                                       continue looprecoveredValue68;
                                       }
                                       case 6: {
                                       com.spire.presentation.packages.sprfrs recoveredValue378 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                       com.spire.presentation.packages.sprfrs recoveredValue379 = recoveredValue378;
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2588__u2553_((long)(4L));
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue379));
                                       com.spire.presentation.packages.sprybs recoveredValue380 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                       com.spire.presentation.drawing.animation.AnimationEffect recoveredValue381 = ((com.spire.presentation.packages.sprybs)(recoveredValue380)).spr_u2509__u2542_();
                                       int recoveredValue385;
                                       joinrecoveredValue382: {
                                 if (recoveredValue381 == null) {
                                          recoveredValue385 = (int)(0);
                                          break joinrecoveredValue382;
                                       } else {
                                          recoveredValue385 = (int)(1);
                                          break joinrecoveredValue382;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u25A5__u2554_((boolean)(((recoveredValue385 & 1) != 0)));
                                       int recoveredValue386 = recoveredValue66 + (1);
                                       int recoveredValue387 = (int)(recoveredValue386);
                                       java.util.Iterator recoveredValue388 = (java.util.Iterator)(recoveredValue65);
                                       recoveredValue66 = recoveredValue387;
                                       recoveredValue67 = recoveredValue388;
                                       continue looprecoveredValue68;
                                       }
                                       case 7: {
                                       com.spire.presentation.packages.sprfrs recoveredValue389 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                       com.spire.presentation.packages.sprfrs recoveredValue390 = recoveredValue389;
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2588__u2553_((long)(5L));
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue390));
                                       com.spire.presentation.packages.sprybs recoveredValue391 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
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
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u25A5__u2554_((boolean)(((recoveredValue396 & 1) != 0)));
                                       int recoveredValue397 = recoveredValue66 + (1);
                                       int recoveredValue398 = (int)(recoveredValue397);
                                       java.util.Iterator recoveredValue399 = (java.util.Iterator)(recoveredValue65);
                                       recoveredValue66 = recoveredValue398;
                                       recoveredValue67 = recoveredValue399;
                                       continue looprecoveredValue68;
                                       }
                                       default: {
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue313));
                                       com.spire.presentation.packages.sprybs recoveredValue400 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue91)).spr_u00A7__u253A_();
                                       com.spire.presentation.drawing.animation.AnimationEffect recoveredValue401 = ((com.spire.presentation.packages.sprybs)(recoveredValue400)).spr_u2509__u2542_();
                                       int recoveredValue405;
                                       joinrecoveredValue402: {
                                 if (recoveredValue401 == null) {
                                          recoveredValue405 = (int)(0);
                                          break joinrecoveredValue402;
                                       } else {
                                          recoveredValue405 = (int)(1);
                                          break joinrecoveredValue402;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprept)(recoveredValue283)).spr_u25A5__u2554_((boolean)(((recoveredValue405 & 1) != 0)));
                                       int recoveredValue406 = recoveredValue66 + (1);
                                       int recoveredValue407 = (int)(recoveredValue406);
                                       java.util.Iterator recoveredValue408 = (java.util.Iterator)(recoveredValue65);
                                       recoveredValue66 = recoveredValue407;
                                       recoveredValue67 = recoveredValue408;
                                       continue looprecoveredValue68;
                                       }
                                    }
                                 } else {
                                    int recoveredValue409 = (int)(recoveredValue66);
                                    java.util.Iterator recoveredValue410 = (java.util.Iterator)(recoveredValue65);
                                    recoveredValue66 = recoveredValue409;
                                    recoveredValue67 = recoveredValue410;
                                    continue looprecoveredValue68;
                                 }
                              } else {
                                 int recoveredValue411 = (int)(recoveredValue66);
                                 java.util.Iterator recoveredValue412 = (java.util.Iterator)(recoveredValue65);
                                 recoveredValue66 = recoveredValue411;
                                 recoveredValue67 = recoveredValue412;
                                 continue looprecoveredValue68;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprgvx[] recoveredValue413 = ((com.spire.presentation.packages.sprzru)(recoveredValue58)).spr_u2587__u254B_();
               com.spire.presentation.packages.sprgvx[] recoveredValue414 = recoveredValue413;
               int recoveredValue415 = recoveredValue413.length;
               int recoveredValue416 = recoveredValue415;
               int recoveredValue417 = 0;
               int recoveredValue418 = (int)(recoveredValue417);
               int recoveredValue419 = (int)(0);
               looprecoveredValue420: while (true) {
                  if (recoveredValue419 >= recoveredValue416) {
                     int recoveredValue421 = 0;
                     com.spire.presentation.collections.TextAnimationCollection recoveredValue422 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getTextAnimations();
                     java.util.Iterator recoveredValue423 = ((java.lang.Iterable)(recoveredValue422)).iterator();
                     java.util.Iterator recoveredValue424 = recoveredValue423;
                     int recoveredValue425 = (int)(recoveredValue421);
                     java.util.Iterator recoveredValue426 = (java.util.Iterator)(recoveredValue423);
                     looprecoveredValue427: while (true) {
                        boolean recoveredValue428 = ((java.util.Iterator)(recoveredValue426)).hasNext();
                        if ((recoveredValue428 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprzru recoveredValue429 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                           com.spire.presentation.packages.sprgvx[] recoveredValue430 = ((com.spire.presentation.packages.sprzru)(recoveredValue429)).spr_u2587__u254B_();
                           int recoveredValue431 = recoveredValue430.length;
                           joinrecoveredValue432: {
                     if (recoveredValue431 != 0) {
                              
                              break joinrecoveredValue432;
                           } else {
                              com.spire.presentation.packages.sprgpt recoveredValue434 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u00AC__u2551_();
                              ((com.spire.presentation.packages.sprgpt)(recoveredValue434)).spr_u2023__u2551_((com.spire.presentation.packages.sprzru)(null));
                              
                              break joinrecoveredValue432;
                           }
                           }
                           com.spire.presentation.collections.AnimationEffectCollection recoveredValue436 = ((com.spire.presentation.drawing.animation.TimeLine)(arg0)).getMainSequence();
                           com.spire.presentation.packages.sprcwr recoveredValue437 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue436)).spr_u00A7__u253A_();
                           com.spire.presentation.packages.sprwvn recoveredValue438 = ((com.spire.presentation.packages.sprcwr)(recoveredValue437)).spr_u2023__u2542_();
                           java.util.Iterator recoveredValue439 = ((java.lang.Iterable)(recoveredValue438)).iterator();
                           java.util.Iterator recoveredValue440 = recoveredValue439;
                           java.util.Iterator recoveredValue441 = (java.util.Iterator)(recoveredValue439);
                           looprecoveredValue442: while (true) {
                              boolean recoveredValue443 = ((java.util.Iterator)(recoveredValue441)).hasNext();
                              if ((recoveredValue443 ? 1 : 0) == 0) {
                                 com.spire.presentation.packages.sprcrx.spr_u2326__u2585_((com.spire.presentation.drawing.animation.TimeLine)(arg0), (com.spire.presentation.ShapeCollection)(arg1), (com.spire.presentation.packages.sprjht)(recoveredValue38), (com.spire.presentation.packages.spryvx)(arg3));
                                 return;
                              } else {
                                 java.lang.Object recoveredValue444 = ((java.util.Iterator)(recoveredValue440)).next();
                                 com.spire.presentation.packages.sprgvx recoveredValue445 = (com.spire.presentation.packages.sprgvx)((java.lang.Object)(recoveredValue444));
                                 com.spire.presentation.packages.sprgvx recoveredValue446 = recoveredValue445;
                                 com.spire.presentation.packages.sprcrx.spr_u2021__u2585_((com.spire.presentation.packages.sprgvx)(recoveredValue446), (com.spire.presentation.packages.sprjht)(recoveredValue38));
                                 java.util.Iterator recoveredValue447 = (java.util.Iterator)(recoveredValue440);
                                 recoveredValue441 = recoveredValue447;
                                 continue looprecoveredValue442;
                              }
                           }
                        } else {
                           java.lang.Object recoveredValue448 = ((java.util.Iterator)(recoveredValue424)).next();
                           com.spire.presentation.drawing.animation.TextAnimation recoveredValue449 = (com.spire.presentation.drawing.animation.TextAnimation)((java.lang.Object)(recoveredValue448));
                           com.spire.presentation.drawing.animation.TextAnimation recoveredValue450 = recoveredValue449;
                           int recoveredValue451 = 0;
                           com.spire.presentation.packages.sprybs recoveredValue452 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                           com.spire.presentation.packages.sprwvn recoveredValue453 = ((com.spire.presentation.packages.sprybs)(recoveredValue452)).spr_u253D__u2542_();
                           java.util.Iterator recoveredValue454 = ((java.lang.Iterable)(recoveredValue453)).iterator();
                           java.util.Iterator recoveredValue455 = recoveredValue454;
                           int recoveredValue456 = (int)(recoveredValue451);
                           looprecoveredValue457: while (true) {
                              boolean recoveredValue458 = ((java.util.Iterator)(recoveredValue455)).hasNext();
                              if ((recoveredValue458 ? 1 : 0) == 0) {
                                 if (recoveredValue456 == 0) {
                                    com.spire.presentation.packages.sprcrx.spr_u2586__u2584_((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450), (int)(recoveredValue425));
                                    boolean recoveredValue459 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u2026_;
                                    if ((recoveredValue459 ? 1 : 0) == 0) {
                                       com.spire.presentation.packages.sprzru recoveredValue460 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                                       if (!(recoveredValue460 != null)) {
                                          com.spire.presentation.packages.sprcqq recoveredValue464 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprjrj.spr_u2156__u201C_((java.lang.String)(("Fxn{fbnyi6ecnzc6k\u007ftb'\u007ft6iys6nxnbnwk\u007f}sc"))))));
                                          throw recoveredValue464;
                                       }
                                       com.spire.presentation.packages.sprzru recoveredValue465 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                                       com.spire.presentation.packages.sprrxs recoveredValue466 = ((com.spire.presentation.packages.sprzru)(recoveredValue465)).spr_u2528__u2578_();
                                       java.lang.String recoveredValue467 = "bldP";
                                       com.spire.presentation.packages.sprgvx recoveredValue468 = ((com.spire.presentation.packages.sprrxs)(recoveredValue466)).spr_u25A7__u2506_((java.lang.String)(recoveredValue467));
                                       com.spire.presentation.packages.sprvzs recoveredValue469 = ((com.spire.presentation.packages.sprgvx)(recoveredValue468)).spr_u2514__u2022_();
                                       com.spire.presentation.packages.sprept recoveredValue470 = (com.spire.presentation.packages.sprept)((java.lang.Object)(recoveredValue469));
                                       com.spire.presentation.packages.sprept recoveredValue471 = recoveredValue470;
                                       com.spire.presentation.packages.sprybs recoveredValue472 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                       com.spire.presentation.IShape recoveredValue473 = ((com.spire.presentation.packages.sprybs)(recoveredValue472)).spr_u2544__u253A_();
                                       joinrecoveredValue474: {
                                 if (recoveredValue473 == null) {
                                          
                                          break joinrecoveredValue474;
                                       } else {
                                          com.spire.presentation.packages.sprybs recoveredValue476 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                          com.spire.presentation.IShape recoveredValue477 = ((com.spire.presentation.packages.sprybs)(recoveredValue476)).spr_u2544__u253A_();
                                          java.lang.String recoveredValue478 = com.spire.presentation.packages.sprcrx.spr_u2588__u2584_((com.spire.presentation.IShape)(recoveredValue477));
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2580__u2555_((java.lang.String)(recoveredValue478));
                                          
                                          break joinrecoveredValue474;
                                       }
                                       }
                                       long recoveredValue480 = (long)(recoveredValue425);
                                       ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2019__u2554_((long)(recoveredValue480));
                                       com.spire.presentation.packages.sprybs recoveredValue481 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                       com.spire.presentation.packages.sprwvn recoveredValue482 = ((com.spire.presentation.packages.sprybs)(recoveredValue481)).spr_u253D__u2542_();
                                       int recoveredValue483 = ((com.spire.presentation.packages.sprwvn)(recoveredValue482)).size();
                                       int recoveredValue487;
                                       joinrecoveredValue484: {
                                 if (recoveredValue483 <= 1) {
                                          recoveredValue487 = (int)(0);
                                          break joinrecoveredValue484;
                                       } else {
                                          recoveredValue487 = (int)(1);
                                          break joinrecoveredValue484;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2587__u2555_((boolean)(((recoveredValue487 & 1) != 0)));
                                       com.spire.presentation.packages.sprybs recoveredValue488 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                       int recoveredValue489 = ((com.spire.presentation.packages.sprybs)(recoveredValue488)).spr_u2526__u2542_();
                                       java.lang.String recoveredValue497;
                                       joinrecoveredValue490: {
                                 if (recoveredValue489 != -2147483648) {
                                          com.spire.presentation.packages.sprybs recoveredValue491 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                          int recoveredValue492 = ((com.spire.presentation.packages.sprybs)(recoveredValue491)).spr_u2526__u2542_();
                                          java.lang.String recoveredValue493 = java.lang.Integer.toString((int)(recoveredValue492));
                                          recoveredValue497 = (java.lang.String)(recoveredValue493);
                                          break joinrecoveredValue490;
                                       } else {
                                          java.lang.String recoveredValue495 = "indefinite";
                                          recoveredValue497 = (java.lang.String)(recoveredValue495);
                                          break joinrecoveredValue490;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u322E__u20DE__u2554_((java.lang.String)(recoveredValue497));
                                       com.spire.presentation.packages.sprybs recoveredValue498 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                       boolean recoveredValue499 = ((com.spire.presentation.packages.sprybs)(recoveredValue498)).spr_u233A__u2542_();
                                       ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2591__u2553_((boolean)(recoveredValue499));
                                       com.spire.presentation.packages.sprfrs recoveredValue500 = com.spire.presentation.packages.sprfrs.spr_u201D_;
                                       com.spire.presentation.packages.sprfrs recoveredValue501 = recoveredValue500;
                                       int[] recoveredValue502 = com.spire.presentation.packages.sprhmx.spr_u2031_;
                                       com.spire.presentation.drawing.animation.ParagraphBuildType recoveredValue503 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).getParagraphBuildType();
                                       int recoveredValue504 = ((com.spire.presentation.drawing.animation.ParagraphBuildType)(recoveredValue503)).ordinal();
                                       int recoveredValue505 = recoveredValue502[recoveredValue504];
                                       switch ((int)(recoveredValue505)) {
                                          case 1: {
                                          com.spire.presentation.packages.sprfrs recoveredValue506 = com.spire.presentation.packages.sprfrs.spr_u00B6_;
                                          com.spire.presentation.packages.sprfrs recoveredValue507 = (com.spire.presentation.packages.sprfrs)(recoveredValue501);
                                          com.spire.presentation.packages.sprfrs recoveredValue508 = (com.spire.presentation.packages.sprfrs)(recoveredValue506);
                                          looprecoveredValue509: while (true) {
                                             if (0 != 0) {
                                                com.spire.presentation.packages.sprfrs recoveredValue510 = (com.spire.presentation.packages.sprfrs)(recoveredValue507);
                                                com.spire.presentation.packages.sprfrs recoveredValue511 = (com.spire.presentation.packages.sprfrs)(recoveredValue508);
                                                recoveredValue507 = recoveredValue510;
                                                recoveredValue508 = recoveredValue511;
                                                continue looprecoveredValue509;
                                             } else {
                                                com.spire.presentation.packages.sprfrs recoveredValue512 = recoveredValue508;
                                                ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue512));
                                                com.spire.presentation.packages.sprybs recoveredValue513 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                                com.spire.presentation.drawing.animation.AnimationEffect recoveredValue514 = ((com.spire.presentation.packages.sprybs)(recoveredValue513)).spr_u2509__u2542_();
                                                int recoveredValue518;
                                                joinrecoveredValue515: {
                                          if (recoveredValue514 == null) {
                                                   recoveredValue518 = (int)(0);
                                                   break joinrecoveredValue515;
                                                } else {
                                                   recoveredValue518 = (int)(1);
                                                   break joinrecoveredValue515;
                                                }
                                                }
                                                ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u25A5__u2554_((boolean)(((recoveredValue518 & 1) != 0)));
                                                int recoveredValue519 = recoveredValue425 + (1);
                                                int recoveredValue520 = (int)(recoveredValue519);
                                                java.util.Iterator recoveredValue521 = (java.util.Iterator)(recoveredValue424);
                                                recoveredValue425 = recoveredValue520;
                                                recoveredValue426 = recoveredValue521;
                                                continue looprecoveredValue427;
                                             }
                                          }
                                          }
                                          case 2: {
                                          com.spire.presentation.packages.sprfrs recoveredValue522 = com.spire.presentation.packages.sprfrs.spr_u2026_;
                                          com.spire.presentation.packages.sprfrs recoveredValue523 = recoveredValue522;
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue523));
                                          com.spire.presentation.packages.sprybs recoveredValue524 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                          com.spire.presentation.drawing.animation.AnimationEffect recoveredValue525 = ((com.spire.presentation.packages.sprybs)(recoveredValue524)).spr_u2509__u2542_();
                                          int recoveredValue529;
                                          joinrecoveredValue526: {
                                    if (recoveredValue525 == null) {
                                             recoveredValue529 = (int)(0);
                                             break joinrecoveredValue526;
                                          } else {
                                             recoveredValue529 = (int)(1);
                                             break joinrecoveredValue526;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u25A5__u2554_((boolean)(((recoveredValue529 & 1) != 0)));
                                          int recoveredValue530 = recoveredValue425 + (1);
                                          int recoveredValue531 = (int)(recoveredValue530);
                                          java.util.Iterator recoveredValue532 = (java.util.Iterator)(recoveredValue424);
                                          recoveredValue425 = recoveredValue531;
                                          recoveredValue426 = recoveredValue532;
                                          continue looprecoveredValue427;
                                          }
                                          case 3: {
                                          com.spire.presentation.packages.sprfrs recoveredValue533 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                          com.spire.presentation.packages.sprfrs recoveredValue534 = recoveredValue533;
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2588__u2553_((long)(1L));
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue534));
                                          com.spire.presentation.packages.sprybs recoveredValue535 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                          com.spire.presentation.drawing.animation.AnimationEffect recoveredValue536 = ((com.spire.presentation.packages.sprybs)(recoveredValue535)).spr_u2509__u2542_();
                                          int recoveredValue540;
                                          joinrecoveredValue537: {
                                    if (recoveredValue536 == null) {
                                             recoveredValue540 = (int)(0);
                                             break joinrecoveredValue537;
                                          } else {
                                             recoveredValue540 = (int)(1);
                                             break joinrecoveredValue537;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u25A5__u2554_((boolean)(((recoveredValue540 & 1) != 0)));
                                          int recoveredValue541 = recoveredValue425 + (1);
                                          int recoveredValue542 = (int)(recoveredValue541);
                                          java.util.Iterator recoveredValue543 = (java.util.Iterator)(recoveredValue424);
                                          recoveredValue425 = recoveredValue542;
                                          recoveredValue426 = recoveredValue543;
                                          continue looprecoveredValue427;
                                          }
                                          case 4: {
                                          com.spire.presentation.packages.sprfrs recoveredValue544 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                          com.spire.presentation.packages.sprfrs recoveredValue545 = recoveredValue544;
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2588__u2553_((long)(2L));
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue545));
                                          com.spire.presentation.packages.sprybs recoveredValue546 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                          com.spire.presentation.drawing.animation.AnimationEffect recoveredValue547 = ((com.spire.presentation.packages.sprybs)(recoveredValue546)).spr_u2509__u2542_();
                                          int recoveredValue551;
                                          joinrecoveredValue548: {
                                    if (recoveredValue547 == null) {
                                             recoveredValue551 = (int)(0);
                                             break joinrecoveredValue548;
                                          } else {
                                             recoveredValue551 = (int)(1);
                                             break joinrecoveredValue548;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u25A5__u2554_((boolean)(((recoveredValue551 & 1) != 0)));
                                          int recoveredValue552 = recoveredValue425 + (1);
                                          int recoveredValue553 = (int)(recoveredValue552);
                                          java.util.Iterator recoveredValue554 = (java.util.Iterator)(recoveredValue424);
                                          recoveredValue425 = recoveredValue553;
                                          recoveredValue426 = recoveredValue554;
                                          continue looprecoveredValue427;
                                          }
                                          case 5: {
                                          com.spire.presentation.packages.sprfrs recoveredValue555 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                          com.spire.presentation.packages.sprfrs recoveredValue556 = recoveredValue555;
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2588__u2553_((long)(3L));
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue556));
                                          com.spire.presentation.packages.sprybs recoveredValue557 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                          com.spire.presentation.drawing.animation.AnimationEffect recoveredValue558 = ((com.spire.presentation.packages.sprybs)(recoveredValue557)).spr_u2509__u2542_();
                                          int recoveredValue562;
                                          joinrecoveredValue559: {
                                    if (recoveredValue558 == null) {
                                             recoveredValue562 = (int)(0);
                                             break joinrecoveredValue559;
                                          } else {
                                             recoveredValue562 = (int)(1);
                                             break joinrecoveredValue559;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u25A5__u2554_((boolean)(((recoveredValue562 & 1) != 0)));
                                          int recoveredValue563 = recoveredValue425 + (1);
                                          int recoveredValue564 = (int)(recoveredValue563);
                                          java.util.Iterator recoveredValue565 = (java.util.Iterator)(recoveredValue424);
                                          recoveredValue425 = recoveredValue564;
                                          recoveredValue426 = recoveredValue565;
                                          continue looprecoveredValue427;
                                          }
                                          case 6: {
                                          com.spire.presentation.packages.sprfrs recoveredValue566 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                          com.spire.presentation.packages.sprfrs recoveredValue567 = recoveredValue566;
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2588__u2553_((long)(4L));
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue567));
                                          com.spire.presentation.packages.sprybs recoveredValue568 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                          com.spire.presentation.drawing.animation.AnimationEffect recoveredValue569 = ((com.spire.presentation.packages.sprybs)(recoveredValue568)).spr_u2509__u2542_();
                                          int recoveredValue573;
                                          joinrecoveredValue570: {
                                    if (recoveredValue569 == null) {
                                             recoveredValue573 = (int)(0);
                                             break joinrecoveredValue570;
                                          } else {
                                             recoveredValue573 = (int)(1);
                                             break joinrecoveredValue570;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u25A5__u2554_((boolean)(((recoveredValue573 & 1) != 0)));
                                          int recoveredValue574 = recoveredValue425 + (1);
                                          int recoveredValue575 = (int)(recoveredValue574);
                                          java.util.Iterator recoveredValue576 = (java.util.Iterator)(recoveredValue424);
                                          recoveredValue425 = recoveredValue575;
                                          recoveredValue426 = recoveredValue576;
                                          continue looprecoveredValue427;
                                          }
                                          case 7: {
                                          com.spire.presentation.packages.sprfrs recoveredValue577 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                          com.spire.presentation.packages.sprfrs recoveredValue578 = recoveredValue577;
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2588__u2553_((long)(5L));
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue578));
                                          com.spire.presentation.packages.sprybs recoveredValue579 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                          com.spire.presentation.drawing.animation.AnimationEffect recoveredValue580 = ((com.spire.presentation.packages.sprybs)(recoveredValue579)).spr_u2509__u2542_();
                                          int recoveredValue584;
                                          joinrecoveredValue581: {
                                    if (recoveredValue580 == null) {
                                             recoveredValue584 = (int)(0);
                                             break joinrecoveredValue581;
                                          } else {
                                             recoveredValue584 = (int)(1);
                                             break joinrecoveredValue581;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u25A5__u2554_((boolean)(((recoveredValue584 & 1) != 0)));
                                          int recoveredValue585 = recoveredValue425 + (1);
                                          int recoveredValue586 = (int)(recoveredValue585);
                                          java.util.Iterator recoveredValue587 = (java.util.Iterator)(recoveredValue424);
                                          recoveredValue425 = recoveredValue586;
                                          recoveredValue426 = recoveredValue587;
                                          continue looprecoveredValue427;
                                          }
                                          default: {
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue501));
                                          com.spire.presentation.packages.sprybs recoveredValue588 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                          com.spire.presentation.drawing.animation.AnimationEffect recoveredValue589 = ((com.spire.presentation.packages.sprybs)(recoveredValue588)).spr_u2509__u2542_();
                                          int recoveredValue593;
                                          joinrecoveredValue590: {
                                    if (recoveredValue589 == null) {
                                             recoveredValue593 = (int)(0);
                                             break joinrecoveredValue590;
                                          } else {
                                             recoveredValue593 = (int)(1);
                                             break joinrecoveredValue590;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprept)(recoveredValue471)).spr_u25A5__u2554_((boolean)(((recoveredValue593 & 1) != 0)));
                                          int recoveredValue594 = recoveredValue425 + (1);
                                          int recoveredValue595 = (int)(recoveredValue594);
                                          java.util.Iterator recoveredValue596 = (java.util.Iterator)(recoveredValue424);
                                          recoveredValue425 = recoveredValue595;
                                          recoveredValue426 = recoveredValue596;
                                          continue looprecoveredValue427;
                                          }
                                       }
                                    } else {
                                       int recoveredValue597 = (int)(recoveredValue425);
                                       java.util.Iterator recoveredValue598 = (java.util.Iterator)(recoveredValue424);
                                       recoveredValue425 = recoveredValue597;
                                       recoveredValue426 = recoveredValue598;
                                       continue looprecoveredValue427;
                                    }
                                 } else {
                                    int recoveredValue599 = (int)(recoveredValue425);
                                    java.util.Iterator recoveredValue600 = (java.util.Iterator)(recoveredValue424);
                                    recoveredValue425 = recoveredValue599;
                                    recoveredValue426 = recoveredValue600;
                                    continue looprecoveredValue427;
                                 }
                              } else {
                                 java.lang.Object recoveredValue601 = ((java.util.Iterator)(recoveredValue455)).next();
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue602 = (com.spire.presentation.drawing.animation.AnimationEffect)((java.lang.Object)(recoveredValue601));
                                 com.spire.presentation.drawing.animation.AnimationEffect recoveredValue603 = recoveredValue602;
                                 com.spire.presentation.packages.sprvcs recoveredValue604 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue602)).spr_u00A7__u253A_();
                                 com.spire.presentation.packages.sprtjt recoveredValue605 = ((com.spire.presentation.packages.sprvcs)(recoveredValue604)).spr_u2159__u2541_();
                                 int recoveredValue609;
                                 joinrecoveredValue606: {
                           if (recoveredValue605 != null) {
                                    recoveredValue609 = (int)(0);
                                    break joinrecoveredValue606;
                                 } else {
                                    recoveredValue609 = (int)(1);
                                    break joinrecoveredValue606;
                                 }
                                 }
                                 int recoveredValue610 = recoveredValue609;
                                 int recoveredValue628;
                                 joinrecoveredValue611: {
                           if (recoveredValue610 != 0) {
                                    recoveredValue628 = (int)(recoveredValue610);
                                    break joinrecoveredValue611;
                                 } else {
                                    com.spire.presentation.ParagraphEx recoveredValue613 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue603)).getStartParagraph();
                                    if (recoveredValue613 == null) {
                                       recoveredValue628 = (int)(recoveredValue610);
                                       break joinrecoveredValue611;
                                    } else {
                                       com.spire.presentation.ParagraphEx recoveredValue615 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue603)).getEndParagraph();
                                       if (recoveredValue615 == null) {
                                          recoveredValue628 = (int)(recoveredValue610);
                                          break joinrecoveredValue611;
                                       } else {
                                          com.spire.presentation.ParagraphEx recoveredValue617 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue603)).getStartParagraph();
                                          com.spire.presentation.collections.ParagraphCollection recoveredValue618 = ((com.spire.presentation.ParagraphEx)(recoveredValue617)).spr_u2594__u2156_();
                                          int recoveredValue625;
                                          joinrecoveredValue619: {
                                    if (recoveredValue618 == null) {
                                             recoveredValue625 = (int)(1);
                                             break joinrecoveredValue619;
                                          } else {
                                             com.spire.presentation.ParagraphEx recoveredValue621 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue603)).getEndParagraph();
                                             com.spire.presentation.collections.ParagraphCollection recoveredValue622 = ((com.spire.presentation.ParagraphEx)(recoveredValue621)).spr_u2594__u2156_();
                                             if (recoveredValue622 != null) {
                                                recoveredValue625 = (int)(0);
                                                break joinrecoveredValue619;
                                             } else {
                                                recoveredValue625 = (int)(1);
                                                break joinrecoveredValue619;
                                             }
                                          }
                                          }
                                          int recoveredValue626 = recoveredValue625;
                                          recoveredValue628 = (int)(recoveredValue626);
                                          break joinrecoveredValue611;
                                       }
                                    }
                                 }
                                 }
                                 if (recoveredValue628 == 0) {
                                    int recoveredValue629 = (int)(recoveredValue628);
                                    recoveredValue456 = recoveredValue629;
                                    continue looprecoveredValue457;
                                 } else {
                                    if (recoveredValue628 == 0) {
                                       com.spire.presentation.packages.sprcrx.spr_u2586__u2584_((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450), (int)(recoveredValue425));
                                       boolean recoveredValue630 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u2026_;
                                       if ((recoveredValue630 ? 1 : 0) == 0) {
                                          com.spire.presentation.packages.sprzru recoveredValue631 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                                          if (!(recoveredValue631 != null)) {
                                             com.spire.presentation.packages.sprcqq recoveredValue635 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprjrj.spr_u2156__u201C_((java.lang.String)(("Fxn{fbnyi6ecnzc6k\u007ftb'\u007ft6iys6nxnbnwk\u007f}sc"))))));
                                             throw recoveredValue635;
                                          }
                                          com.spire.presentation.packages.sprzru recoveredValue636 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                                          com.spire.presentation.packages.sprrxs recoveredValue637 = ((com.spire.presentation.packages.sprzru)(recoveredValue636)).spr_u2528__u2578_();
                                          java.lang.String recoveredValue638 = "bldP";
                                          com.spire.presentation.packages.sprgvx recoveredValue639 = ((com.spire.presentation.packages.sprrxs)(recoveredValue637)).spr_u25A7__u2506_((java.lang.String)(recoveredValue638));
                                          com.spire.presentation.packages.sprvzs recoveredValue640 = ((com.spire.presentation.packages.sprgvx)(recoveredValue639)).spr_u2514__u2022_();
                                          com.spire.presentation.packages.sprept recoveredValue641 = (com.spire.presentation.packages.sprept)((java.lang.Object)(recoveredValue640));
                                          com.spire.presentation.packages.sprept recoveredValue642 = recoveredValue641;
                                          com.spire.presentation.packages.sprybs recoveredValue643 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                          com.spire.presentation.IShape recoveredValue644 = ((com.spire.presentation.packages.sprybs)(recoveredValue643)).spr_u2544__u253A_();
                                          joinrecoveredValue645: {
                                    if (recoveredValue644 == null) {
                                             
                                             break joinrecoveredValue645;
                                          } else {
                                             com.spire.presentation.packages.sprybs recoveredValue647 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                             com.spire.presentation.IShape recoveredValue648 = ((com.spire.presentation.packages.sprybs)(recoveredValue647)).spr_u2544__u253A_();
                                             java.lang.String recoveredValue649 = com.spire.presentation.packages.sprcrx.spr_u2588__u2584_((com.spire.presentation.IShape)(recoveredValue648));
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2580__u2555_((java.lang.String)(recoveredValue649));
                                             
                                             break joinrecoveredValue645;
                                          }
                                          }
                                          long recoveredValue651 = (long)(recoveredValue425);
                                          ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2019__u2554_((long)(recoveredValue651));
                                          com.spire.presentation.packages.sprybs recoveredValue652 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                          com.spire.presentation.packages.sprwvn recoveredValue653 = ((com.spire.presentation.packages.sprybs)(recoveredValue652)).spr_u253D__u2542_();
                                          int recoveredValue654 = ((com.spire.presentation.packages.sprwvn)(recoveredValue653)).size();
                                          int recoveredValue658;
                                          joinrecoveredValue655: {
                                    if (recoveredValue654 <= 1) {
                                             recoveredValue658 = (int)(0);
                                             break joinrecoveredValue655;
                                          } else {
                                             recoveredValue658 = (int)(1);
                                             break joinrecoveredValue655;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2587__u2555_((boolean)(((recoveredValue658 & 1) != 0)));
                                          com.spire.presentation.packages.sprybs recoveredValue659 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                          int recoveredValue660 = ((com.spire.presentation.packages.sprybs)(recoveredValue659)).spr_u2526__u2542_();
                                          java.lang.String recoveredValue668;
                                          joinrecoveredValue661: {
                                    if (recoveredValue660 != -2147483648) {
                                             com.spire.presentation.packages.sprybs recoveredValue662 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                             int recoveredValue663 = ((com.spire.presentation.packages.sprybs)(recoveredValue662)).spr_u2526__u2542_();
                                             java.lang.String recoveredValue664 = java.lang.Integer.toString((int)(recoveredValue663));
                                             recoveredValue668 = (java.lang.String)(recoveredValue664);
                                             break joinrecoveredValue661;
                                          } else {
                                             java.lang.String recoveredValue666 = "indefinite";
                                             recoveredValue668 = (java.lang.String)(recoveredValue666);
                                             break joinrecoveredValue661;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u322E__u20DE__u2554_((java.lang.String)(recoveredValue668));
                                          com.spire.presentation.packages.sprybs recoveredValue669 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                          boolean recoveredValue670 = ((com.spire.presentation.packages.sprybs)(recoveredValue669)).spr_u233A__u2542_();
                                          ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2591__u2553_((boolean)(recoveredValue670));
                                          com.spire.presentation.packages.sprfrs recoveredValue671 = com.spire.presentation.packages.sprfrs.spr_u201D_;
                                          com.spire.presentation.packages.sprfrs recoveredValue672 = recoveredValue671;
                                          int[] recoveredValue673 = com.spire.presentation.packages.sprhmx.spr_u2031_;
                                          com.spire.presentation.drawing.animation.ParagraphBuildType recoveredValue674 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).getParagraphBuildType();
                                          int recoveredValue675 = ((com.spire.presentation.drawing.animation.ParagraphBuildType)(recoveredValue674)).ordinal();
                                          int recoveredValue676 = recoveredValue673[recoveredValue675];
                                          switch ((int)(recoveredValue676)) {
                                             case 1: {
                                             com.spire.presentation.packages.sprfrs recoveredValue677 = com.spire.presentation.packages.sprfrs.spr_u00B6_;
                                             com.spire.presentation.packages.sprfrs recoveredValue678 = (com.spire.presentation.packages.sprfrs)(recoveredValue672);
                                             com.spire.presentation.packages.sprfrs recoveredValue679 = (com.spire.presentation.packages.sprfrs)(recoveredValue677);
                                             looprecoveredValue680: while (true) {
                                                if (0 != 0) {
                                                   com.spire.presentation.packages.sprfrs recoveredValue681 = (com.spire.presentation.packages.sprfrs)(recoveredValue678);
                                                   com.spire.presentation.packages.sprfrs recoveredValue682 = (com.spire.presentation.packages.sprfrs)(recoveredValue679);
                                                   recoveredValue678 = recoveredValue681;
                                                   recoveredValue679 = recoveredValue682;
                                                   continue looprecoveredValue680;
                                                } else {
                                                   com.spire.presentation.packages.sprfrs recoveredValue683 = recoveredValue679;
                                                   ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue683));
                                                   com.spire.presentation.packages.sprybs recoveredValue684 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                                   com.spire.presentation.drawing.animation.AnimationEffect recoveredValue685 = ((com.spire.presentation.packages.sprybs)(recoveredValue684)).spr_u2509__u2542_();
                                                   int recoveredValue689;
                                                   joinrecoveredValue686: {
                                             if (recoveredValue685 == null) {
                                                      recoveredValue689 = (int)(0);
                                                      break joinrecoveredValue686;
                                                   } else {
                                                      recoveredValue689 = (int)(1);
                                                      break joinrecoveredValue686;
                                                   }
                                                   }
                                                   ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u25A5__u2554_((boolean)(((recoveredValue689 & 1) != 0)));
                                                   int recoveredValue690 = recoveredValue425 + (1);
                                                   int recoveredValue691 = (int)(recoveredValue690);
                                                   java.util.Iterator recoveredValue692 = (java.util.Iterator)(recoveredValue424);
                                                   recoveredValue425 = recoveredValue691;
                                                   recoveredValue426 = recoveredValue692;
                                                   continue looprecoveredValue427;
                                                }
                                             }
                                             }
                                             case 2: {
                                             com.spire.presentation.packages.sprfrs recoveredValue693 = com.spire.presentation.packages.sprfrs.spr_u2026_;
                                             com.spire.presentation.packages.sprfrs recoveredValue694 = recoveredValue693;
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue694));
                                             com.spire.presentation.packages.sprybs recoveredValue695 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                             com.spire.presentation.drawing.animation.AnimationEffect recoveredValue696 = ((com.spire.presentation.packages.sprybs)(recoveredValue695)).spr_u2509__u2542_();
                                             int recoveredValue700;
                                             joinrecoveredValue697: {
                                       if (recoveredValue696 == null) {
                                                recoveredValue700 = (int)(0);
                                                break joinrecoveredValue697;
                                             } else {
                                                recoveredValue700 = (int)(1);
                                                break joinrecoveredValue697;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u25A5__u2554_((boolean)(((recoveredValue700 & 1) != 0)));
                                             int recoveredValue701 = recoveredValue425 + (1);
                                             int recoveredValue702 = (int)(recoveredValue701);
                                             java.util.Iterator recoveredValue703 = (java.util.Iterator)(recoveredValue424);
                                             recoveredValue425 = recoveredValue702;
                                             recoveredValue426 = recoveredValue703;
                                             continue looprecoveredValue427;
                                             }
                                             case 3: {
                                             com.spire.presentation.packages.sprfrs recoveredValue704 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                             com.spire.presentation.packages.sprfrs recoveredValue705 = recoveredValue704;
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2588__u2553_((long)(1L));
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue705));
                                             com.spire.presentation.packages.sprybs recoveredValue706 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                             com.spire.presentation.drawing.animation.AnimationEffect recoveredValue707 = ((com.spire.presentation.packages.sprybs)(recoveredValue706)).spr_u2509__u2542_();
                                             int recoveredValue711;
                                             joinrecoveredValue708: {
                                       if (recoveredValue707 == null) {
                                                recoveredValue711 = (int)(0);
                                                break joinrecoveredValue708;
                                             } else {
                                                recoveredValue711 = (int)(1);
                                                break joinrecoveredValue708;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u25A5__u2554_((boolean)(((recoveredValue711 & 1) != 0)));
                                             int recoveredValue712 = recoveredValue425 + (1);
                                             int recoveredValue713 = (int)(recoveredValue712);
                                             java.util.Iterator recoveredValue714 = (java.util.Iterator)(recoveredValue424);
                                             recoveredValue425 = recoveredValue713;
                                             recoveredValue426 = recoveredValue714;
                                             continue looprecoveredValue427;
                                             }
                                             case 4: {
                                             com.spire.presentation.packages.sprfrs recoveredValue715 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                             com.spire.presentation.packages.sprfrs recoveredValue716 = recoveredValue715;
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2588__u2553_((long)(2L));
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue716));
                                             com.spire.presentation.packages.sprybs recoveredValue717 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                             com.spire.presentation.drawing.animation.AnimationEffect recoveredValue718 = ((com.spire.presentation.packages.sprybs)(recoveredValue717)).spr_u2509__u2542_();
                                             int recoveredValue722;
                                             joinrecoveredValue719: {
                                       if (recoveredValue718 == null) {
                                                recoveredValue722 = (int)(0);
                                                break joinrecoveredValue719;
                                             } else {
                                                recoveredValue722 = (int)(1);
                                                break joinrecoveredValue719;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u25A5__u2554_((boolean)(((recoveredValue722 & 1) != 0)));
                                             int recoveredValue723 = recoveredValue425 + (1);
                                             int recoveredValue724 = (int)(recoveredValue723);
                                             java.util.Iterator recoveredValue725 = (java.util.Iterator)(recoveredValue424);
                                             recoveredValue425 = recoveredValue724;
                                             recoveredValue426 = recoveredValue725;
                                             continue looprecoveredValue427;
                                             }
                                             case 5: {
                                             com.spire.presentation.packages.sprfrs recoveredValue726 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                             com.spire.presentation.packages.sprfrs recoveredValue727 = recoveredValue726;
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2588__u2553_((long)(3L));
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue727));
                                             com.spire.presentation.packages.sprybs recoveredValue728 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                             com.spire.presentation.drawing.animation.AnimationEffect recoveredValue729 = ((com.spire.presentation.packages.sprybs)(recoveredValue728)).spr_u2509__u2542_();
                                             int recoveredValue733;
                                             joinrecoveredValue730: {
                                       if (recoveredValue729 == null) {
                                                recoveredValue733 = (int)(0);
                                                break joinrecoveredValue730;
                                             } else {
                                                recoveredValue733 = (int)(1);
                                                break joinrecoveredValue730;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u25A5__u2554_((boolean)(((recoveredValue733 & 1) != 0)));
                                             int recoveredValue734 = recoveredValue425 + (1);
                                             int recoveredValue735 = (int)(recoveredValue734);
                                             java.util.Iterator recoveredValue736 = (java.util.Iterator)(recoveredValue424);
                                             recoveredValue425 = recoveredValue735;
                                             recoveredValue426 = recoveredValue736;
                                             continue looprecoveredValue427;
                                             }
                                             case 6: {
                                             com.spire.presentation.packages.sprfrs recoveredValue737 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                             com.spire.presentation.packages.sprfrs recoveredValue738 = recoveredValue737;
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2588__u2553_((long)(4L));
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue738));
                                             com.spire.presentation.packages.sprybs recoveredValue739 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                             com.spire.presentation.drawing.animation.AnimationEffect recoveredValue740 = ((com.spire.presentation.packages.sprybs)(recoveredValue739)).spr_u2509__u2542_();
                                             int recoveredValue744;
                                             joinrecoveredValue741: {
                                       if (recoveredValue740 == null) {
                                                recoveredValue744 = (int)(0);
                                                break joinrecoveredValue741;
                                             } else {
                                                recoveredValue744 = (int)(1);
                                                break joinrecoveredValue741;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u25A5__u2554_((boolean)(((recoveredValue744 & 1) != 0)));
                                             int recoveredValue745 = recoveredValue425 + (1);
                                             int recoveredValue746 = (int)(recoveredValue745);
                                             java.util.Iterator recoveredValue747 = (java.util.Iterator)(recoveredValue424);
                                             recoveredValue425 = recoveredValue746;
                                             recoveredValue426 = recoveredValue747;
                                             continue looprecoveredValue427;
                                             }
                                             case 7: {
                                             com.spire.presentation.packages.sprfrs recoveredValue748 = com.spire.presentation.packages.sprfrs.spr_u2031_;
                                             com.spire.presentation.packages.sprfrs recoveredValue749 = recoveredValue748;
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2588__u2553_((long)(5L));
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue749));
                                             com.spire.presentation.packages.sprybs recoveredValue750 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                             com.spire.presentation.drawing.animation.AnimationEffect recoveredValue751 = ((com.spire.presentation.packages.sprybs)(recoveredValue750)).spr_u2509__u2542_();
                                             int recoveredValue755;
                                             joinrecoveredValue752: {
                                       if (recoveredValue751 == null) {
                                                recoveredValue755 = (int)(0);
                                                break joinrecoveredValue752;
                                             } else {
                                                recoveredValue755 = (int)(1);
                                                break joinrecoveredValue752;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u25A5__u2554_((boolean)(((recoveredValue755 & 1) != 0)));
                                             int recoveredValue756 = recoveredValue425 + (1);
                                             int recoveredValue757 = (int)(recoveredValue756);
                                             java.util.Iterator recoveredValue758 = (java.util.Iterator)(recoveredValue424);
                                             recoveredValue425 = recoveredValue757;
                                             recoveredValue426 = recoveredValue758;
                                             continue looprecoveredValue427;
                                             }
                                             default: {
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u2446__u2553_((com.spire.presentation.packages.sprfrs)(recoveredValue672));
                                             com.spire.presentation.packages.sprybs recoveredValue759 = ((com.spire.presentation.drawing.animation.TextAnimation)(recoveredValue450)).spr_u00A7__u253A_();
                                             com.spire.presentation.drawing.animation.AnimationEffect recoveredValue760 = ((com.spire.presentation.packages.sprybs)(recoveredValue759)).spr_u2509__u2542_();
                                             int recoveredValue764;
                                             joinrecoveredValue761: {
                                       if (recoveredValue760 == null) {
                                                recoveredValue764 = (int)(0);
                                                break joinrecoveredValue761;
                                             } else {
                                                recoveredValue764 = (int)(1);
                                                break joinrecoveredValue761;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprept)(recoveredValue642)).spr_u25A5__u2554_((boolean)(((recoveredValue764 & 1) != 0)));
                                             int recoveredValue765 = recoveredValue425 + (1);
                                             int recoveredValue766 = (int)(recoveredValue765);
                                             java.util.Iterator recoveredValue767 = (java.util.Iterator)(recoveredValue424);
                                             recoveredValue425 = recoveredValue766;
                                             recoveredValue426 = recoveredValue767;
                                             continue looprecoveredValue427;
                                             }
                                          }
                                       } else {
                                          int recoveredValue768 = (int)(recoveredValue425);
                                          java.util.Iterator recoveredValue769 = (java.util.Iterator)(recoveredValue424);
                                          recoveredValue425 = recoveredValue768;
                                          recoveredValue426 = recoveredValue769;
                                          continue looprecoveredValue427;
                                       }
                                    } else {
                                       int recoveredValue770 = (int)(recoveredValue425);
                                       java.util.Iterator recoveredValue771 = (java.util.Iterator)(recoveredValue424);
                                       recoveredValue425 = recoveredValue770;
                                       recoveredValue426 = recoveredValue771;
                                       continue looprecoveredValue427;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprgvx recoveredValue772 = recoveredValue414[recoveredValue418];
                     com.spire.presentation.packages.sprgvx recoveredValue773 = recoveredValue772;
                     java.lang.String recoveredValue774 = "bldP";
                     java.lang.String recoveredValue775 = ((com.spire.presentation.packages.sprgvx)(recoveredValue773)).spr_u232D__uFEFF__u2014_();
                     boolean recoveredValue776 = ((java.lang.String)(recoveredValue774)).equals((java.lang.Object)(recoveredValue775));
                     joinrecoveredValue777: {
               if ((recoveredValue776 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue777;
                     } else {
                        com.spire.presentation.packages.sprzru recoveredValue779 = ((com.spire.presentation.packages.sprgst)(arg2)).spr_u2517__u2551_();
                        ((com.spire.presentation.packages.sprzru)(recoveredValue779)).spr_u2158__u2578_((com.spire.presentation.packages.sprgvx)(recoveredValue773));
                        
                        break joinrecoveredValue777;
                     }
                     }
                     int recoveredValue781 = recoveredValue418 + (1);
                     int recoveredValue782 = (int)(recoveredValue781);
                     int recoveredValue783 = (int)(recoveredValue781);
                     recoveredValue418 = recoveredValue782;
                     recoveredValue419 = recoveredValue783;
                     continue looprecoveredValue420;
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue784 = ((java.util.Iterator)(recoveredValue52)).next();
            com.spire.presentation.collections.AnimationEffectCollection recoveredValue785 = (com.spire.presentation.collections.AnimationEffectCollection)((java.lang.Object)(recoveredValue784));
            com.spire.presentation.collections.AnimationEffectCollection recoveredValue786 = recoveredValue785;
            int[] recoveredValue787 = new int[1];
            recoveredValue787[0] = recoveredValue53;
            int[] recoveredValue788 = recoveredValue787;
            com.spire.presentation.packages.sprxlx.spr_u2591__u2584_((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue786), (int[])(recoveredValue788), (com.spire.presentation.packages.sprjht)(recoveredValue38), (com.spire.presentation.packages.spryvx)(arg3));
            int recoveredValue789 = recoveredValue788[0];
            int recoveredValue790 = recoveredValue789;
            int recoveredValue791 = (int)(recoveredValue790);
            java.util.Iterator recoveredValue792 = (java.util.Iterator)(recoveredValue52);
            recoveredValue53 = recoveredValue791;
            recoveredValue54 = recoveredValue792;
            continue looprecoveredValue55;
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u233B__u2585_/* $VF was: spr⌻▅ */(TimeLine timeline, sprgst sprgst, sprapx sprapx) throws Exception {
      if (sprgst != null && sprgst.spr_u21C6__u2555_/* $VF was: spr⇆╕ */() != null && sprgst.spr_u21C6__u2555_/* $VF was: spr⇆╕ */().spr_u250A__u2555_/* $VF was: spr┊╕ */().length != 0) {
         sprset a;
         if ((a = spr_u251A__u2585_/* $VF was: spr┚▅ */(sprgst.spr_u21C6__u2555_/* $VF was: spr⇆╕ */().spr_u250A__u2555_/* $VF was: spr┊╕ */()[0])).spr_u2586__u2122_/* $VF was: spr▆™ */() != sprtfr.spr_u203C_) {
            throw new sprcqq(sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("6f\u000fj.f\fjLC\rn\u0006#Bj\u0010}\r}B}\u0007n\u0006f\fhB|\u000ef\u0006jL"));
         }

         if (a.spr_u2523__u2554_/* $VF was: spr┣╔ */() != null && a.spr_u2523__u2554_/* $VF was: spr┣╔ */().spr_u250A__u2555_/* $VF was: spr┊╕ */().length != 0) {
            sprgvx[] ax;
            int i = (ax = a.spr_u2523__u2554_/* $VF was: spr┣╔ */().spr_u250A__u2555_/* $VF was: spr┊╕ */()).length;

            int j;
            for (int j1 = j = 0; j1 < i; j1 = ++j) {
               sprgvx axx;
               sprset axxx;
               if ((axxx = spr_u251A__u2585_/* $VF was: spr┚▅ */(axx = ax[j])).spr_u2586__u2122_/* $VF was: spr▆™ */() == sprtfr.spr_u201D_) {
                  sprxlx.spr_u258A__u2584_/* $VF was: spr▊▄ */(
                     timeline.getMainSequence(), spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axx.spr_u2514__u2022_/* $VF was: spr└• */(), sprsat.class), sprapx
                  );
               } else if (axxx.spr_u2586__u2122_/* $VF was: spr▆™ */() == sprtfr.spr_u00B6_) {
                  sprxlx.spr_u258A__u2584_/* $VF was: spr▊▄ */(
                     timeline.getInteractiveSequences().add(null), spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axx.spr_u2514__u2022_/* $VF was: spr└• */(), sprsat.class), sprapx
                  );
               } else if ("video".equals(axx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
                  timeline.getMainSequence().spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u2023__u2542_/* $VF was: spr‣╂ */().add(axx);
               }
            }

            try {
               sprwvn sprwvnx;
               (sprwvnx = new sprwvn()).add(timeline.getMainSequence());
               Iterator iterator1 = timeline.getInteractiveSequences().iterator();
               Iterator iterator5 = iterator1;

               while (iterator5.hasNext()) {
                  AnimationEffectCollection animationeffectcollection1 = (AnimationEffectCollection)iterator1.next();
                  iterator5 = iterator1;
                  sprwvnx.add(animationeffectcollection1);
               }

               Iterator iterator2 = sprwvnx.iterator();

               label177:
               while (iterator2.hasNext()) {
                  AnimationEffectCollection animationeffectcollection2;
                  Iterator iterator3 = (animationeffectcollection2 = (AnimationEffectCollection)iterator2.next())
                     .spr_u00A7__u253A_/* $VF was: spr§┺ */()
                     .spr_u2550__u2509_/* $VF was: spr═┉ */()
                     .iterator();

                  while (true) {
                     iterator5 = iterator3;

                     while (true) {
                        if (!iterator5.hasNext()) {
                           continue label177;
                        }

                        AnimationEffect animationeffect1;
                        AnimationEffect animationeffect2 = animationeffect1 = (AnimationEffect)iterator3.next();
                        animationeffect2.spr_u203C_ = (Shape)animationeffect2.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u2440__u2542_/* $VF was: spr⑀╂ */();
                        animationeffect1.spr_u2022_ = animationeffect1.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u2582__u2512_/* $VF was: spr▂┒ */();
                        animationeffect1.spr_uFE34_ = animationeffect1.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u2243__u2542_/* $VF was: spr≃╂ */();
                        if (animationeffect1.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u3004__u2541_/* $VF was: spr〄╁ */() < 0) {
                           TextAnimation textanimation = new TextAnimation();
                           if (animationeffect1.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u250D__u2542_/* $VF was: spr┍╂ */() != null) {
                              textanimation.spr_u2018_ = ParagraphBuildType.CUST;
                           }

                           if (animationeffect1.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u250D__u2542_/* $VF was: spr┍╂ */() != null) {
                              textanimation.spr_u2018_ = ParagraphBuildType.CUST;
                           }

                           textanimation.spr_u2026_ = true;
                           textanimation.spr_u2518__u253A_/* $VF was: spr┘┺ */(animationeffectcollection2);
                           textanimation.spr_u2513__u253A_/* $VF was: spr┓┺ */(animationeffect1);
                           if (animationeffect1.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u232D__u2542_/* $VF was: spr⌭╂ */()) {
                              textanimation.setBackground(animationeffect1);
                           }

                           textanimation.spr_u2031_ = (Shape)animationeffect1.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u2440__u2542_/* $VF was: spr⑀╂ */();
                           textanimation.spr_u2511__u253A_/* $VF was: spr┑┺ */();
                           timeline.spr_u201D_.spr_u2021__u3020_/* $VF was: spr‡〠 */(textanimation);
                           if (animationeffect1.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u250D__u2542_/* $VF was: spr┍╂ */() != null) {
                              animationeffect1.spr_u2103__u2539_/* $VF was: spr℃┹ */(
                                 (int)animationeffect1.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u250D__u2542_/* $VF was: spr┍╂ */().spr_u2503__u254B_/* $VF was: spr┃╋ */()
                              );
                              animationeffect1.spr_u2586__u2539_/* $VF was: spr▆┹ */(
                                 (int)animationeffect1.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u250D__u2542_/* $VF was: spr┍╂ */().spr_u2503__uFE34_/* $VF was: spr┃︴ */()
                              );
                           }
                           break;
                        }

                        iterator5 = iterator3;
                     }
                  }
               }

               if (sprgst.spr_u2517__u2551_/* $VF was: spr┗║ */() != null) {
                  sprgvx[] asprgvx1;
                  j = (asprgvx1 = sprgst.spr_u2517__u2551_/* $VF was: spr┗║ */().spr_u2587__u254B_/* $VF was: spr▇╋ */()).length;

                  for (int i1 = 0; i1 < j; i1++) {
                     sprgvx sprgvx = asprgvx1[i1];
                     switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
                        case 0: {

                           sprept sprept;
                           int k = spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */((sprept = (sprept)sprgvx.spr_u2514__u2022_/* $VF was: spr└• */()).spr_u25CD__u2555_/* $VF was: spr◍╕ */());
                           IShape ishape = null;
                           if (sprapx.spr_u251E__u2584_/* $VF was: spr┞▄ */().spr_u215F__u00AC_/* $VF was: spr⅟¬ */(Integer.toString(k))) {
                              ishape = (IShape)sprapx.spr_u251E__u2584_/* $VF was: spr┞▄ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(Integer.toString(k));
                           }

                           long l = sprept.spr_u222B__u2554_/* $VF was: spr∫╔ */();
                           TextAnimation textanimation1 = timeline.getTextAnimations().spr_u252A__u2538_/* $VF was: spr┪┸ */();
                           Iterator iterator = sprwvnx.iterator();

                           while (iterator.hasNext()) {
                              AnimationEffectCollection axx;
                              if ((axx = (AnimationEffectCollection)iterator.next()).spr_u2529__u3020_/* $VF was: spr┩〠 */(ishape).size() > 0) {
                                 textanimation1.spr_u2518__u253A_/* $VF was: spr┘┺ */(axx);
                              }
                           }

                           sprept spreptx;
                           if (textanimation1.spr_u2506__u2539_/* $VF was: spr┆┹ */() != null) {
                              sprwvn sprwvnx__local491_38;
                              Iterator iterator4 = (sprwvnx__local491_38 = textanimation1.spr_u2506__u2539_/* $VF was: spr┆┹ */().spr_u2529__u3020_/* $VF was: spr┩〠 */(ishape)).iterator();

                              while (iterator4.hasNext()) {
                                 AnimationEffect axx;
                                 if ((axx = (AnimationEffect)iterator4.next()).spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u3004__u2541_/* $VF was: spr〄╁ */() == (l & 4294967295L)) {
                                    sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(textanimation1.spr_u201C_, axx);
                                    if (axx.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u232D__u2542_/* $VF was: spr⌭╂ */()) {
                                       textanimation1.setBackground(axx);
                                    }
                                 }
                              }

                              textanimation1.spr_u2031_ = (Shape)((AnimationEffect)sprwvnx__local491_38.get(0)).spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u2440__u2542_/* $VF was: spr⑀╂ */();
                              spreptx = sprept;
                           } else {
                              textanimation1.spr_u2031_ = (Shape)ishape;
                              spreptx = sprept;
                           }

                           String s = spreptx.spr_u2526__u2542_/* $VF was: spr┦╂ */() != null ? sprept.spr_u2526__u2542_/* $VF was: spr┦╂ */() : "indefinite";
                           textanimation1.spr_u201D_ = "indefinite".equals(s) ? Integer.MIN_VALUE : Integer.parseInt(s);
                           textanimation1.spr_u2020_ = sprept.spr_u215C__u2554_/* $VF was: spr⅜╔ */();
                           textanimation1.spr_u2511__u253A_/* $VF was: spr┑┺ */();
                           switch (sprhmx.spr_u201D_[sprept.spr_u257E__u2557_/* $VF was: spr╾╗ */().ordinal()]) {
                              case 1:
                              case 2:

                                 textanimation1.setParagraphBuildType(ParagraphBuildType.WHOLE);
                                 break;
                              case 3:
                                 textanimation1.setParagraphBuildType(ParagraphBuildType.ALL_AT_ONCE);
                                 break;
                              case 4:
                                 switch ((int)sprept.spr_u2587__u2553_/* $VF was: spr▇╓ */()) {
                                    case 1:

                                       textanimation1.setParagraphBuildType(ParagraphBuildType.PARAGRAPHS_1);
                                       break;
                                    case 2:
                                       textanimation1.setParagraphBuildType(ParagraphBuildType.PARAGRAPHS_2);
                                       break;
                                    case 3:
                                       textanimation1.setParagraphBuildType(ParagraphBuildType.PARAGRAPHS_3);
                                       break;
                                    case 4:
                                       textanimation1.setParagraphBuildType(ParagraphBuildType.PARAGRAPHS_4);
                                       break;
                                    case 5:
                                       textanimation1.setParagraphBuildType(ParagraphBuildType.PARAGRAPHS_5);
                                 }
                           }
                        }
                        case 1:
                        case 2:
                        case 3:
                           break;
                        default:
                           throw new sprcqq();
                     }
                  }
               }
            } catch (sprcqq sprcqq) {
               throw new sprcqq(sprjrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("usfrnx`6fxn{fbnyi6`dhcw6awnzbr)"), sprcqq);
            }
         }
      }
   }

   public static String spr_u2591__u2539_/* $VF was: spr░┹ */(float f) {
      return sprpaia.spr_u2517__u222B__uFEFF__u2014_/* $VF was: spr┗∫﻿— */(f)
         ? "indefinite"
         : spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */((long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 1000.0F));
   }

   public static float spr_u2159__u2584_/* $VF was: spr⅙▄ */(AudioVolumeType audiovolumetype) {
      if (audiovolumetype == AudioVolumeType.LOUD) {
         return 0.8F;
      } else if (audiovolumetype == AudioVolumeType.MEDIUM) {
         return 0.5F;
      } else {
         return audiovolumetype == AudioVolumeType.LOW ? 0.2F : 0.0F;
      }
   }

   public static boolean spr_u252C__u2585_(com.spire.presentation.packages.sprlkt arg0, java.lang.String arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprcrx.spr_u252E__u2584_((com.spire.presentation.packages.sprlkt)(arg0), (java.lang.String)(arg1));
      return recoveredValue0;
   }

   private static void spr_u2021__u2585_(com.spire.presentation.packages.sprgvx arg0, com.spire.presentation.packages.sprjht arg1) throws java.lang.Exception {
      com.spire.presentation.packages.sprvzs recoveredValue0 = ((com.spire.presentation.packages.sprgvx)(arg0)).spr_u2514__u2022_();
      java.lang.Class recoveredValue1 = com.spire.presentation.packages.sprlkt.class;
      java.lang.Object recoveredValue2 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue0), (java.lang.Class)(recoveredValue1));
      com.spire.presentation.packages.sprlkt recoveredValue3 = (com.spire.presentation.packages.sprlkt)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprlkt recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprrxs recoveredValue5 = ((com.spire.presentation.packages.sprjht)(arg1)).spr_u203B__u2554_();
      java.lang.String recoveredValue6 = "video";
      com.spire.presentation.packages.sprgvx recoveredValue7 = ((com.spire.presentation.packages.sprrxs)(recoveredValue5)).spr_u25A7__u2506_((java.lang.String)(recoveredValue6));
      com.spire.presentation.packages.sprvzs recoveredValue8 = ((com.spire.presentation.packages.sprgvx)(recoveredValue7)).spr_u2514__u2022_();
      com.spire.presentation.packages.sprlkt recoveredValue9 = (com.spire.presentation.packages.sprlkt)((java.lang.Object)(recoveredValue8));
      com.spire.presentation.packages.sprhht recoveredValue10 = ((com.spire.presentation.packages.sprlkt)(recoveredValue9)).spr_u252A__u2553_();
      com.spire.presentation.packages.sprset recoveredValue11 = ((com.spire.presentation.packages.sprhht)(recoveredValue10)).spr_u2541__u2555_();
      com.spire.presentation.packages.spreet recoveredValue12 = ((com.spire.presentation.packages.sprset)(recoveredValue11)).spr_u2595__u2554_();
      com.spire.presentation.packages.sprhht recoveredValue13 = ((com.spire.presentation.packages.sprlkt)(recoveredValue4)).spr_u252A__u2553_();
      com.spire.presentation.packages.sprset recoveredValue14 = ((com.spire.presentation.packages.sprhht)(recoveredValue13)).spr_u2541__u2555_();
      com.spire.presentation.packages.spryft recoveredValue15 = ((com.spire.presentation.packages.sprset)(recoveredValue14)).spr_u2158__u2554_();
      ((com.spire.presentation.packages.spreet)(recoveredValue12)).spr_u201C__u2555_((com.spire.presentation.packages.spryft)(recoveredValue15));
      com.spire.presentation.packages.sprhht recoveredValue16 = ((com.spire.presentation.packages.sprlkt)(recoveredValue9)).spr_u252A__u2553_();
      com.spire.presentation.packages.sprvet recoveredValue17 = ((com.spire.presentation.packages.sprhht)(recoveredValue16)).spr_u2579__u2554_();
      com.spire.presentation.packages.sprhht recoveredValue18 = ((com.spire.presentation.packages.sprlkt)(recoveredValue4)).spr_u252A__u2553_();
      com.spire.presentation.packages.sprvet recoveredValue19 = ((com.spire.presentation.packages.sprhht)(recoveredValue18)).spr_u2579__u2554_();
      com.spire.presentation.packages.sprgvx recoveredValue20 = ((com.spire.presentation.packages.sprvet)(recoveredValue19)).spr_u2504__u21C7_();
      ((com.spire.presentation.packages.sprvet)(recoveredValue17)).spr_u2046__u2554_((com.spire.presentation.packages.sprgvx)(recoveredValue20));
      return;
   }

   private static boolean spr_u252E__u2584_(com.spire.presentation.packages.sprlkt arg0, java.lang.String arg1) {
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
               com.spire.presentation.packages.sprfnx recoveredValue15 = new com.spire.presentation.packages.sprfnx((com.spire.presentation.packages.sprzwba)(recoveredValue13), (com.spire.presentation.packages.sprjht)(arg2));
               boolean recoveredValue16 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).contains((java.lang.Object)(recoveredValue15));
               if ((recoveredValue16 ? 1 : 0) != 0) {
                  continue looprecoveredValue6;
               } else {
                  com.spire.presentation.packages.sprcrx.spr_u2505__u2585_((com.spire.presentation.packages.sprzwba)(recoveredValue13), (com.spire.presentation.packages.sprjht)(arg2), (com.spire.presentation.packages.spryvx)(arg3));
                  continue looprecoveredValue6;
               }
            }
         }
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
                           com.spire.presentation.packages.sprybt recoveredValue29 = com.spire.presentation.packages.sprcrx.spr_u25A4__u2584_((com.spire.presentation.packages.sprgvx)(recoveredValue28));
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
                              com.spire.presentation.packages.sprybt recoveredValue139 = com.spire.presentation.packages.sprcrx.spr_u25A4__u2584_((com.spire.presentation.packages.sprgvx)(recoveredValue138));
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


   public sprcrx() {
      super();
      return;
   }
}
