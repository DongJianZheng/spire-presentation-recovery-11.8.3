package com.spire.presentation.packages;

import java.util.Iterator;

public class sprfkga extends sprkkga {
   private String spr_u201D_;
   private sprwvn spr_u2031_;

   public sprfkga(sprrkha sprrkha) {
      super(sprrkha);
   }

   @Override
   public void spr_u252E__u203B__uFEFF__u2014_/* $VF was: spr┮※﻿— */(sprhnga sprhnga) {
      if (sprhnga.spr_u2529__u203C__uFEFF__u2014_/* $VF was: spr┩‼﻿— */() != null) {
         sprhnga.spr_u2529__u203C__uFEFF__u2014_/* $VF was: spr┩‼﻿— */().spr_u25D1__u203C__uFEFF__u2014_/* $VF was: spr◑‼﻿— */(sprhnga, this.spr_u2534__u203B__uFEFF__u2014_/* $VF was: spr┴※﻿— */());
      }

      if (this.spr_u2031_ == null) {
         String s = sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "l\n{\flQ.\u001d.\u001c.\u001f?Q\"\u0002k\u001f$\u0005k\u0002>\u0001;\u001e9\u0005.\u0015k\u00108Q*Q?\u0014&\u0001'\u0010?\u0014k\u0012$\u001f?\u0014%\u0005k\u0018%Q\u0013\"\u0007%k@eAe"
         );
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = this.spr_u201D_;
         throw new sprgiga(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject), null);
      }

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         ((sprfqga)iterator.next()).spr_u252E__u203B__uFEFF__u2014_/* $VF was: spr┮※﻿— */(sprhnga);
      }
   }

   @Override
   public void spr_u2523__u2013_/* $VF was: spr┣– */() {
   }

   @Override
   public void spr_u250D__u203C__uFEFF__u2014_/* $VF was: spr┍‼﻿— */(sprrkha sprrkha) {
      if (sprrkha.spr_u2529__u203C__uFEFF__u2014_/* $VF was: spr┩‼﻿— */() != null) {
         sprrkha.spr_u2529__u203C__uFEFF__u2014_/* $VF was: spr┩‼﻿— */().spr_u2539__u203B__uFEFF__u2014_/* $VF was: spr┹※﻿— */(this.spr_u2534__u203B__uFEFF__u2014_/* $VF was: spr┴※﻿— */());
      }

      this.spr_u201D_ = sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */().spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      if (sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */().spr_u322E__u20DE__u06E9__uFEFF__u2014_/* $VF was: spr㈮⃞۩﻿— */()) {
         sprrkha sprrkhax;
         do {
            if (sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */().spr_u2586__u2122_/* $VF was: spr▆™ */() == 1
               && sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005U\u000fX\u0001U\u0000_").equals(sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */().spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               if (!"http://www.w3.org/1999/XSL/Transform".equals(sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */().spr_u25A0__u250E_/* $VF was: spr■┎ */())) {
                  sprrkhax = sprrkha;
                  continue;
               }

               if (this.spr_u2031_ == null) {
                  this.spr_u2031_ = new sprwvn();
               }

               this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprfqga(sprrkha));
            }

            sprrkhax = sprrkha;
         } while (sprrkhax.spr_u253D__u2031_/* $VF was: spr┽‱ */().spr_u252F__uFE3B__uFEFF__u2014_/* $VF was: spr┯︻﻿— */());

         sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */().spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */();
      }
   }
}
