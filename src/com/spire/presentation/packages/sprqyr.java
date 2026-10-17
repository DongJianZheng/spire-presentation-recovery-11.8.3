package com.spire.presentation.packages;

import java.util.Iterator;

public final class sprqyr {
   private static sprqyr spr_u2026_;
   private sprwvn spr_u203C_ = new sprwvn();
   private static Object spr_u201D_ = new Object();
   private sprwvn spr_u2031_ = new sprwvn();

   public static sprqyr spr_u232C__u2527_/* $VF was: spr⌬┧ */() {
      if (null == spr_u2026_) {
         synchronized (spr_u201D_) {
            if (null == spr_u2026_) {
               spr_u2026_ = new sprqyr();
            }
         }
      }

      return spr_u2026_;
   }

   public sprgga spr_u2506__u2543_/* $VF was: spr┆╃ */(String s, boolean i, boolean j) throws Exception {
      if (this.spr_u203C_.size() == 0) {
         String s2 = sprazia.spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(
            sprsyia.spr_u2503__u232B__uFEFF__u2014_/* $VF was: spr┃⌫﻿— */(sprbcja.spr_u2157__u232B__uFEFF__u2014_/* $VF was: spr⅗⌫﻿— */(37)).spr_u2551__u250C_/* $VF was: spr║┌ */(),
            sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */("2*\u001a1\u0007")
         );
         this.spr_u215D__u2543_/* $VF was: spr⅝╃ */(s2);
      }

      String s3 = sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018,\u001egRa\u0018.\u001e");
      Object[] aobject = new Object[3];
      boolean flag = true;
      aobject[0] = s;
      aobject[1] = i ? sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0007\u001b)\u0010") : "";
      aobject[2] = j ? sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */("CU\u0017}\u000fu\u0000") : "";
      String s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
      sprgga sprgga = null;
      Iterator iterator = this.spr_u203C_.iterator();

      while (true) {
         if (iterator.hasNext()) {
            if ((sprgga = ((sprmbs)iterator.next()).spr_u2535__u2544_/* $VF was: spr┵╄ */(s1)) == null) {
               continue;
            }

            sprgga = sprgga;
            break;
         }

         sprgga = sprgga;
         break;
      }

      if (sprgga == null) {
         iterator = this.spr_u2031_.iterator();

         while (iterator.hasNext()) {
            sprgga sprggax;
            if ((sprggax = (sprgga)iterator.next()).spr_u215A__u00A9_/* $VF was: spr⅚© */().toLowerCase() == s1.toLowerCase()) {
               return sprggax;
            }
         }
      }

      if (sprgga == null) {
         iterator = this.spr_u203C_.iterator();

         while (iterator.hasNext()) {
            if ((sprgga = ((sprmbs)iterator.next()).spr_u2535__u2544_/* $VF was: spr┵╄ */("Arial")) != null) {
               return sprgga;
            }
         }
      }

      return sprgga;
   }

   public void spr_u203B__u2543_/* $VF was: spr※╃ */(sprxfa sprxfa) {
      if (sprxfa == null) {
         throw new NullPointerException("source");
      }

      this.spr_u203C_.add(new sprmbs(sprxfa));
   }

   public void spr_u215D__u2543_/* $VF was: spr⅝╃ */(String s) throws Exception {
      if (sprsyia.spr_u2547__u2516_/* $VF was: spr╇┖ */(s)) {
         this.spr_u203B__u2543_/* $VF was: spr※╃ */(new sprmfr(s));
      }
   }

   public void spr_u25A1__u2543_/* $VF was: spr□╃ */() {
      this.spr_u203C_.clear();
      this.spr_u2031_.clear();
   }

   public void spr_u2538__u2543_/* $VF was: spr┸╃ */(sprgga sprgga) {
      if (sprgga == null) {
         throw new NullPointerException("font");
      }

      this.spr_u2031_.add(sprgga);
   }
}
