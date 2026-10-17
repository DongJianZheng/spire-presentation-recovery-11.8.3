package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprxzo {
   private static final sprusca spr_u2031_;

   static {
      String[] astring = new String[12];
      boolean flag = true;
      astring[0] = "application/vnd.openxmlformats-package.relationships+xml";
      astring[1] = "image/bmp";
      astring[2] = "image/x-emf";
      astring[3] = "image/gif";
      astring[4] = "image/jpeg";
      astring[5] = "image/x-pcz";
      astring[6] = "image/png";
      astring[7] = "image/x-wmf";
      astring[8] = "application/vnd.openxmlformats-officedocument.obfuscatedFont";
      astring[9] = "application/vnd.openxmlformats-package.digital-signature-origin";
      astring[10] = "application/vnd.openxmlformats-package.digital-signature-certificate";
      astring[11] = "image/svg+xml";
      spr_u2031_ = new sprusca(astring);
   }

   public static void spr_u2511__u2516_/* $VF was: spr┑┖ */(sprdto sprdto, boolean i) {
      spravp spravpx = new spravp();
      spravp spravpx__local29_14 = new spravp();

      for (Object __recoveredObject31 : sprdto.spr_u257D__u2516_/* $VF was: spr╽┖ */()) { sprqyo sprqyox = (sprqyo)__recoveredObject31;
         switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprqyox.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */())) {
            case 0:
               break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:

               spravpx__local29_14.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprqyox.spr_u222D__u222B_/* $VF was: spr∭∫ */(), sprqyox.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */());
               break;
            default:
               spravpx__local29_14.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprqyox.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprqyox.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */());
         }
      }

      sprqyo sprqyo = new sprqyo("/[Content_Types].xml", "");
      sprdto.spr_u257D__u2516_/* $VF was: spr╽┖ */().spr_u2154__u2516_/* $VF was: spr⅔┖ */(sprqyo);
      sprwin sprwin = new sprwin(sprqyo.spr_u25D1__u250D_/* $VF was: spr◑┍ */(), (boolean)i);
      sprwin.spr_u2594__u00AC_/* $VF was: spr▔¬ */("Types");
      sprwin.spr_u253B__u00A9_/* $VF was: spr┻© */("xmlns", "http://schemas.openxmlformats.org/package/2006/content-types");

      Iterator iterator;
      for (Iterator iterator2 = iterator = spravpx__local29_14.iterator(); iterator2.hasNext(); iterator2 = iterator) {
         sprnyja sprnyjax;
         spr_u2528__u251A_/* $VF was: spr┨┚ */((String)(sprnyjax = (sprnyja)iterator.next()).getKey(), (String)sprnyjax.getValue(), sprwin);
      }

      spr_u2528__u251A_/* $VF was: spr┨┚ */("rels", "application/vnd.openxmlformats-package.relationships+xml", sprwin);
      spr_u2528__u251A_/* $VF was: spr┨┚ */("xml", "application/xml", sprwin);

      for (Iterator iterator1 = iterator = spravpx__local29_14.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprnyja sprnyja;
         spr_u232E__u251A_/* $VF was: spr⌮┚ */((String)(sprnyja = (sprnyja)iterator.next()).getKey(), (String)sprnyja.getValue(), sprwin);
      }

      sprwin.spr_u322E__u20DE__u00AC_/* $VF was: spr㈮⃞¬ */();
   }

   private static void spr_u2528__u251A_(String arg0, String arg1, sprwin arg2) {
      arg2.spr_u2541__u00A9_("Default");
      arg2.spr_u253B__u00A9_("Extension", arg0);
      arg2.spr_u253B__u00A9_("ContentType", arg1);
      arg2.spr_u2109__u00AC_();
   }

   private static void spr_u232E__u251A_(java.lang.String arg0, java.lang.String arg1, com.spire.presentation.packages.sprwin arg2) {
      java.lang.String recoveredValue0 = "ContentType";
      java.lang.String recoveredValue1 = "PartName";
      java.lang.String recoveredValue2 = "Override";
      ((com.spire.presentation.packages.sprwin)(arg2)).spr_u2541__u00A9_((java.lang.String)(recoveredValue2));
      ((com.spire.presentation.packages.sprwin)(arg2)).spr_u253B__u00A9_((java.lang.String)(recoveredValue1), (java.lang.String)(arg0));
      ((com.spire.presentation.packages.sprwin)(arg2)).spr_u253B__u00A9_((java.lang.String)(recoveredValue0), (java.lang.String)(arg1));
      ((com.spire.presentation.packages.sprwin)(arg2)).spr_u2109__u00AC_();
      return;
   }
}
