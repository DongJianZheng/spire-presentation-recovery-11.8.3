package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;
import javax.print.attribute.standard.MediaTray;

public class sprylfa {
   private static Map<Integer, MediaTray> spr_u201D_ = new HashMap<>();
   private static Map<MediaTray, sprdaka> spr_u2031_ = new HashMap<>();

   static {
      spr_u322E__u20DE__u201D__uFEFF__u2014_/* $VF was: spr㈮⃞”﻿— */(MediaTray.TOP, new sprdaka(sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0005\u0019\u0010\u001b"), 1));
      spr_u322E__u20DE__u201D__uFEFF__u2014_/* $VF was: spr㈮⃞”﻿— */(MediaTray.MIDDLE, new sprdaka(sprqsfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011l8a0`"), 3));
      spr_u322E__u20DE__u201D__uFEFF__u2014_/* $VF was: spr㈮⃞”﻿— */(MediaTray.MANUAL, new sprdaka(sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\b\u001b\u001c\u0014\u0005"), 4));
      spr_u322E__u20DE__u201D__uFEFF__u2014_/* $VF was: spr㈮⃞”﻿— */(MediaTray.ENVELOPE, new sprdaka(sprqsfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019k*`0j,`"), 5));
      spr_u322E__u20DE__u201D__uFEFF__u2014_/* $VF was: spr㈮⃞”﻿— */(MediaTray.MANUAL, new sprdaka(sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\b\u001b\u001c\u0014\u00053\f\u0010\r"), 6));
      spr_u322E__u20DE__u201D__uFEFF__u2014_/* $VF was: spr㈮⃞”﻿— */(MediaTray.LARGE_CAPACITY, new sprdaka(sprqsfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("I=w;`\u001fd,d?l(|"), 11));
      spr_u322E__u20DE__u201D__uFEFF__u2014_/* $VF was: spr㈮⃞”﻿— */(
         MediaTray.MAIN, new sprdaka(sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u0014\u001b\u0012\f6\b\u0005\b\u0016\u0000\u0001\u0010"), 14)
      );
      spr_u322E__u20DE__u201D__uFEFF__u2014_/* $VF was: spr㈮⃞”﻿— */(MediaTray.MAIN, new sprdaka(sprqsfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fp/q3h"), 257));
   }

   public static sprdaka spr_u00A7__u2021__uFEFF__u2014_/* $VF was: spr§‡﻿— */(MediaTray mediatray) {
      return null;
   }

   public static MediaTray spr_u2247__u2021__uFEFF__u2014_/* $VF was: spr≇‡﻿— */(Integer integer) {
      return (MediaTray)spr_u201D_.get(integer) == null && integer.equals(7) ? MediaTray.SIDE : MediaTray.MAIN;
   }

   private static void spr_u322E__u20DE__u201D__uFEFF__u2014_(MediaTray arg0, sprdaka arg1) {
      spr_u2031_.put(arg0, arg1);
      spr_u201D_.put(arg1.spr_u25A5__u2530_(), arg0);
   }
}
