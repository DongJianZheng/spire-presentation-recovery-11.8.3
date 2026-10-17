package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class sprcog implements sprve {
   private static Map spr_u2026_ = new HashMap();
   private static Set spr_u203C_ = new HashSet();
   private static Map spr_u201D_ = new HashMap();
   private static Map spr_u2031_ = new HashMap();

   @Override
   public sprddm spr_u21A0__u2013_/* $VF was: spr↠– */(sprlem sprlem) {
      if (sprlem == null) {
         throw new NullPointerException(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7&4* ;s\u0000\u001a\u000bs& o=:?#"));
      }

      sprddm sprddm;
      return (sprddm = (sprddm)spr_u2031_.get(sprlem)) == null ? new sprddm(sprlem) : sprddm;
   }

   @Override
   public sprddm spr_u2524_/* $VF was: spr┤ */(String s) {
      sprlem sprlem;
      if ((sprlem = (sprlem)spr_u201D_.get(s)) != null) {
         return this.spr_u21A0__u2013_/* $VF was: spr↠– */(sprlem);
      }

      try {
         return this.spr_u21A0__u2013_/* $VF was: spr↠– */(new sprlem(s));
      } catch (IllegalArgumentException illegalargumentexception) {
         return null;
      }
   }

   static {
      spr_u2026_.put(sprgt.spr_u00AE_, sprgt.spr_u2020_);
      spr_u2026_.put(sprgt.spr_u201D_, sprdl.spr_u251D__uFEFF__u2014_);
      spr_u2026_.put(sprgt.spr_u201C_, sprdl.spr_u251D__uFEFF__u2014_);
      spr_u2026_.put(sprgt.spr_u2031_, sprgt.spr_u2020_);
      spr_u2026_.put(sprdl.spr_u246B_, sprwr.spr_u2243_);
      spr_u2026_.put(sprdl.spr_u2522_, sprwr.spr_u233B_);
      spr_u2026_.put(sprdl.spr_u2516_, sprwr.spr_u00B6_);
      spr_u2026_.put(sprdl.spr_u2339_, sprwr.spr_u2013_);
      spr_u2026_.put(sprdl.spr_u250C_, sprwr.spr_uFE3B_);
      spr_u2026_.put(sprdl.spr_uFE34_, sprwr.spr_u222B_);
      spr_u2026_.put(sprdl.spr_u2518_, sprdl.spr_u06E9_);
      spr_u2026_.put(sprdl.spr_u2243_, sprdl.spr_u251D__uFEFF__u2014_);
      spr_u2026_.put(sprdl.spr_u2514_, sprdl.spr_u258F__uFEFF__u2014_);
      spr_u2026_.put(sprdl.spr_u2538_, sprgt.spr_u2020_);
      spr_u2026_.put(sprbr.spr_u21A1_, sprgt.spr_u2020_);
      spr_u2026_.put(sprbr.spr_u2506_, sprwr.spr_u2243_);
      spr_u2026_.put(sprbr.spr_u2046_, sprwr.spr_u233B_);
      spr_u2026_.put(sprbr.spr_u2122_, sprwr.spr_u00B6_);
      spr_u2026_.put(sprbr.spr_u232D_, sprwr.spr_u2013_);
      spr_u2026_.put(sprbr.spr_u250C_, sprgt.spr_u2020_);
      spr_u2026_.put(sprhv.spr_u2122_, sprgt.spr_u2020_);
      spr_u2026_.put(sprhv.spr_u2020_, sprwr.spr_u2243_);
      spr_u2026_.put(sprhv.spr_u201D_, sprwr.spr_u233B_);
      spr_u2026_.put(sprhv.spr_uFEFF__u2014_, sprwr.spr_u00B6_);
      spr_u2026_.put(sprhv.spr_u2026_, sprwr.spr_u2013_);
      spr_u2026_.put(sprhv.spr_u2031_, sprwr.spr_u00AE_);
      spr_u2026_.put(sprhv.spr_u224B_, sprwr.spr_u2506_);
      spr_u2026_.put(sprhv.spr_u00B6_, sprwr.spr_u2247_);
      spr_u2026_.put(sprhv.spr_u2023_, sprwr.spr_u2326_);
      spr_u2026_.put(sprhv.spr_u203C_, spris.spr_u2013_);
      spr_u2026_.put(sprws.spr_u2019_, sprgt.spr_u2020_);
      spr_u2026_.put(sprws.spr_u2031_, sprwr.spr_u2243_);
      spr_u2026_.put(sprws.spr_u203B_, sprwr.spr_u233B_);
      spr_u2026_.put(sprws.spr_u203C_, sprwr.spr_u00B6_);
      spr_u2026_.put(sprws.spr_u2020_, sprwr.spr_u2013_);
      spr_u2026_.put(sprwr.spr_u2046_, sprwr.spr_u2243_);
      spr_u2026_.put(sprwr.spr_u2042_, sprwr.spr_u233B_);
      spr_u2026_.put(sprwr.spr_u232E_, sprwr.spr_u00B6_);
      spr_u2026_.put(sprwr.spr_u250A_, sprwr.spr_u2013_);
      spr_u2026_.put(sprwr.spr_u2020_, sprwr.spr_u00AE_);
      spr_u2026_.put(sprwr.spr_u2440_, sprwr.spr_u2506_);
      spr_u2026_.put(sprwr.spr_u2031_, sprwr.spr_u2247_);
      spr_u2026_.put(sprwr.spr_u2504_, sprwr.spr_u2326_);
      spr_u2026_.put(sprwr.spr_u2023_, sprwr.spr_u00AE_);
      spr_u2026_.put(sprwr.spr_u00A7_, sprwr.spr_u2506_);
      spr_u2026_.put(sprwr.spr_u2510_, sprwr.spr_u2247_);
      spr_u2026_.put(sprwr.spr_u2507_, sprwr.spr_u2326_);
      spr_u2026_.put(sprwr.spr_u233A_, sprwr.spr_u00AE_);
      spr_u2026_.put(sprwr.spr_u00AC_, sprwr.spr_u2506_);
      spr_u2026_.put(sprwr.spr_u250D_, sprwr.spr_u2247_);
      spr_u2026_.put(sprwr.spr_u2022_, sprwr.spr_u2326_);
      spr_u2026_.put(spris.spr_u00A9_, spris.spr_u2018_);
      spr_u2026_.put(spris.spr_u232C_, spris.spr_u2013_);
      spr_u2026_.put(spris.spr_u00B6_, spris.spr_u2022_);
      spr_u2026_.put(sprqo.spr_u2122_, sprqo.spr_u00B6_);
      spr_u2026_.put(sprqo.spr_uFE3B_, sprqo.spr_u00B6_);
      spr_u2026_.put(sprdt.spr_u2026_, sprdt.spr_u2031_);
      spr_u2026_.put(sprdt.spr_u2122_, sprdt.spr_u201D_);
      spr_u2026_.put(sprjv.spr_u251D_, sprwr.spr_u2326_);
      spr_u2026_.put(sprjv.spr_u2523_, sprwr.spr_u2013_);
      spr_u2026_.put(sprjv.spr_u251A_, sprwr.spr_u233B_);
      spr_u2026_.put(sprjv.spr_u2530__uFEFF__u2014_, sprwr.spr_u233B_);
      spr_u2026_.put(sprjv.spr_u2529_, sprwr.spr_uFE34_);
      spr_u2026_.put(sprjv.spr_u2503__uFEFF__u2014_, sprwr.spr_uFE34_);
      spr_u2026_.put(sprjv.spr_u203C_, sprwr.spr_u233B_);
      spr_u2026_.put(sprjv.spr_u2328_, sprwr.spr_u233B_);
      spr_u2026_.put(sprjv.spr_u2581_, sprwr.spr_uFE34_);
      spr_u2026_.put(sprjv.spr_u203B_, sprwr.spr_uFE34_);
      spr_u2026_.put(sprjv.spr_u25A5_, sprwr.spr_u233B_);
      spr_u2026_.put(sprjv.spr_u258A_, sprwr.spr_u233B_);
      spr_u2026_.put(sprjv.spr_u2242__uFEFF__u2014_, sprwr.spr_uFE34_);
      spr_u2026_.put(sprjv.spr_u2510_, sprwr.spr_uFE34_);
      spr_u2026_.put(sprjv.spr_u2243_, sprwr.spr_uFE34_);
      spr_u2026_.put(sprjv.spr_u258F_, sprwr.spr_uFE34_);
      spr_u2026_.put(sprjv.spr_u21A0_, sprwr.spr_uFE34_);
      spr_u2026_.put(sprjv.spr_u250C_, sprwr.spr_uFE34_);
      spr_u2026_.put(sprjv.spr_u258F__uFEFF__u2014_, sprwr.spr_u2013_);
      spr_u2026_.put(sprjv.spr_u2532__uFEFF__u2014_, sprwr.spr_u2326_);
      spr_u2026_.put(sprjv.spr_u2520__uFEFF__u2014_, sprwr.spr_uFE34_);
      spr_u2026_.put(sprrq.spr_u2122_, sprwr.spr_u233B_);
      spr_u2026_.put(sprrq.spr_u2444_, sprrq.spr_u2507_);
      spr_u2026_.put(sprgz.spr_u2022_, sprwr.spr_u2026_);
      spr_u2026_.put(sprgz.spr_u2046_, sprwr.spr_uFE34_);
      spr_u2026_.put(sprgz.spr_u2031_, sprwr.spr_u2026_);
      spr_u2026_.put(sprgz.spr_u201C_, sprwr.spr_uFE34_);
      spr_u201D_.put("SHA-1", sprgt.spr_u2020_);
      spr_u201D_.put("SHA-224", sprwr.spr_u2243_);
      spr_u201D_.put("SHA-256", sprwr.spr_u233B_);
      spr_u201D_.put("SHA-384", sprwr.spr_u00B6_);
      spr_u201D_.put("SHA-512", sprwr.spr_u2013_);
      spr_u201D_.put(sprpdi.spr_u2156__u201C_/* $VF was: spr⅖“ */("X2JW>K9W9H?"), sprwr.spr_uFE3B_);
      spr_u201D_.put(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u001b\u000e~zb}~}fy"), sprwr.spr_u222B_);
      spr_u201D_.put("SHA1", sprgt.spr_u2020_);
      spr_u201D_.put(sprpdi.spr_u2156__u201C_/* $VF was: spr⅖“ */(")C;9H?"), sprwr.spr_u2243_);
      spr_u201D_.put("SHA256", sprwr.spr_u233B_);
      spr_u201D_.put("SHA384", sprwr.spr_u00B6_);
      spr_u201D_.put("SHA512", sprwr.spr_u2013_);
      spr_u201D_.put(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0007\u0012zb}~}a{"), sprwr.spr_uFE3B_);
      spr_u201D_.put("SHA512-256", sprwr.spr_u222B_);
      spr_u201D_.put(sprpdi.spr_u2156__u201C_/* $VF was: spr⅖“ */(")C;8W9H?"), sprwr.spr_u00AE_);
      spr_u201D_.put("SHA3-256", sprwr.spr_u2506_);
      spr_u201D_.put(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0007\u0012|~|k{"), sprwr.spr_u2247_);
      spr_u201D_.put(sprpdi.spr_u2156__u201C_/* $VF was: spr⅖“ */(")C;8W>K9"), sprwr.spr_u2326_);
      spr_u201D_.put("SHAKE128", sprwr.spr_u2026_);
      spr_u201D_.put("SHAKE256", sprwr.spr_uFE34_);
      spr_u201D_.put(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u001b\u000e\u0018\n~~aw"), sprwr.spr_u2026_);
      spr_u201D_.put(sprpdi.spr_u2156__u201C_/* $VF was: spr⅖“ */("X2J1NW9O="), sprwr.spr_uFE34_);
      spr_u201D_.put(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u0000\u0000\u001b`{b~"), sprqo.spr_u00B6_);
      spr_u201D_.put(sprpdi.spr_u2156__u201C_/* $VF was: spr⅖“ */("L5X.8N:K&H;K9W9O="), sprdt.spr_u2031_);
      spr_u201D_.put(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001c\u001c\u0007|g~bba\u007fb}~zb}"), sprdt.spr_u201D_);
      spr_u201D_.put(sprpdi.spr_u2156__u201C_/* $VF was: spr⅖“ */("F>9"), sprdl.spr_u06E9_);
      spr_u201D_.put(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0017{"), sprdl.spr_u251D__uFEFF__u2014_);
      spr_u201D_.put("MD5", sprdl.spr_u258F__uFEFF__u2014_);
      spr_u201D_.put(sprpdi.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y3[?F>:H3"), spris.spr_u2018_);
      spr_u201D_.put("RIPEMD160", spris.spr_u2013_);
      spr_u201D_.put(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u001a\u001f\u0016\u0002\u0017}fy"), spris.spr_u2022_);
      spr_u201D_.put(sprpdi.spr_u2156__u201C_/* $VF was: spr⅖“ */("X78"), sprrq.spr_u2507_);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprgt.spr_u2020_, true);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprwr.spr_u2243_, false);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprwr.spr_u233B_, false);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprwr.spr_u00B6_, false);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprwr.spr_u2013_, false);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprwr.spr_uFE3B_, false);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprwr.spr_u222B_, false);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprwr.spr_u00AE_, false);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprwr.spr_u2506_, false);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprwr.spr_u2247_, false);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprwr.spr_u2326_, false);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprwr.spr_u2026_, false);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprwr.spr_uFE34_, false);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprqo.spr_u00B6_, true);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprdt.spr_u2031_, false);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprdt.spr_u201D_, false);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprdl.spr_u06E9_, true);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprdl.spr_u251D__uFEFF__u2014_, true);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(sprdl.spr_u258F__uFEFF__u2014_, true);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(spris.spr_u2018_, true);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(spris.spr_u2013_, true);
      spr_u257C__u2326_/* $VF was: spr╼⌦ */(spris.spr_u2022_, true);
      spr_u203C_.add(sprtu.spr_u203C_);
      spr_u203C_.add(sprjv.spr_u250C__uFEFF__u2014_);
      spr_u203C_.add(sprjv.spr_u2020__uFEFF__u2014_);
      spr_u203C_.add(sprjv.spr_u222B_);
      spr_u203C_.add(sprjv.spr_u224C_);
      spr_u203C_.add(sprjv.spr_uFE3C_);
      spr_u203C_.add(sprjv.spr_uFE3B_);
      spr_u203C_.add(sprjv.spr_u258F_);
      spr_u203C_.add(sprjv.spr_u21A0_);
   }

   @Override
   public com.spire.presentation.packages.sprddm spr_u2588__u2013_(com.spire.presentation.packages.sprddm arg0) {
      com.spire.presentation.packages.sprlem recoveredValue0 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprlem recoveredValue1 = recoveredValue0;
      java.util.Set recoveredValue2 = com.spire.presentation.packages.sprcog.spr_u203C_;
      boolean recoveredValue3 = ((java.util.Set)(recoveredValue2)).contains((java.lang.Object)(recoveredValue1));
      if ((recoveredValue3 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprlem recoveredValue4 = com.spire.presentation.packages.sprdl.spr_u2545_;
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprlem)(recoveredValue1)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue4));
         if ((recoveredValue5 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprlem recoveredValue6 = com.spire.presentation.packages.sprtu.spr_u2020_;
            boolean recoveredValue7 = ((com.spire.presentation.packages.sprlem)(recoveredValue1)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue6));
            if ((recoveredValue7 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprlem recoveredValue8 = com.spire.presentation.packages.sprdl.spr_u201D_;
               boolean recoveredValue9 = ((com.spire.presentation.packages.sprlem)(recoveredValue1)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue8));
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  java.util.Map recoveredValue10 = com.spire.presentation.packages.sprcog.spr_u2026_;
                  com.spire.presentation.packages.sprlem recoveredValue11 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
                  java.lang.Object recoveredValue12 = ((java.util.Map)(recoveredValue10)).get((java.lang.Object)(recoveredValue11));
                  com.spire.presentation.packages.sprlem recoveredValue13 = (com.spire.presentation.packages.sprlem)(recoveredValue12);
                  com.spire.presentation.packages.sprlem recoveredValue14 = recoveredValue13;
                  com.spire.presentation.packages.sprddm recoveredValue15 = ((com.spire.presentation.packages.sprcog)(this)).spr_u21A0__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue14));
                  return (com.spire.presentation.packages.sprddm)(recoveredValue15);
               } else {
                  com.spire.presentation.packages.sprlem recoveredValue16 = com.spire.presentation.packages.sprwr.spr_u233B_;
                  com.spire.presentation.packages.sprlem recoveredValue17 = recoveredValue16;
                  com.spire.presentation.packages.sprddm recoveredValue18 = ((com.spire.presentation.packages.sprcog)(this)).spr_u21A0__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue17));
                  return (com.spire.presentation.packages.sprddm)(recoveredValue18);
               }
            } else {
               com.spire.presentation.packages.sprlem recoveredValue19 = com.spire.presentation.packages.sprwr.spr_u2013_;
               com.spire.presentation.packages.sprlem recoveredValue20 = recoveredValue19;
               com.spire.presentation.packages.sprddm recoveredValue21 = ((com.spire.presentation.packages.sprcog)(this)).spr_u21A0__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue20));
               return (com.spire.presentation.packages.sprddm)(recoveredValue21);
            }
         } else {
            com.spire.presentation.packages.sprco recoveredValue22 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
            com.spire.presentation.packages.sprrsm recoveredValue23 = com.spire.presentation.packages.sprrsm.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
            com.spire.presentation.packages.sprddm recoveredValue24 = ((com.spire.presentation.packages.sprrsm)(recoveredValue23)).spr_u2541__u2013_();
            com.spire.presentation.packages.sprlem recoveredValue25 = ((com.spire.presentation.packages.sprddm)(recoveredValue24)).spr_u250F_();
            com.spire.presentation.packages.sprlem recoveredValue26 = recoveredValue25;
            com.spire.presentation.packages.sprddm recoveredValue27 = ((com.spire.presentation.packages.sprcog)(this)).spr_u21A0__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue26));
            return (com.spire.presentation.packages.sprddm)(recoveredValue27);
         }
      } else {
         com.spire.presentation.packages.sprddm recoveredValue32 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprwr.spr_u203C_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprktm((long)(512L)))));
         return (com.spire.presentation.packages.sprddm)(recoveredValue32);
      }
   }

   private static void spr_u257C__u2326_(sprlem arg0, boolean arg1) {
      sprddm var2;
      if (arg1) {
         var2 = new sprddm(arg0, sprpen.spr_u2031_);
      } else {
         var2 = new sprddm(arg0);
      }

      spr_u2031_.put(arg0, var2);
   }
}
