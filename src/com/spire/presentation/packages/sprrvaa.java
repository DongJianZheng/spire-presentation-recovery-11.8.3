package com.spire.presentation.packages;

import java.util.Iterator;

public class sprrvaa extends sprvyaa {
   private sprupaa spr_u2031_ = new sprupaa();

   @Override
   public void spr_u232B__u2543_/* $VF was: spr⌫╃ */(sprsaa sprsaa) {
      Iterator a;
      if (sprsaa != null) {
         for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
            ((sprvyaa)a.next()).spr_u232B__u2543_/* $VF was: spr⌫╃ */(sprsaa);
         }
      }
   }

   @Override
   public void spr_u2530__u2019_/* $VF was: spr┰’ */(Object object) {
      this.spr_u2031_.spr_u2530__u2019_/* $VF was: spr┰’ */(object);
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      this.spr_u2031_.spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2031_.spr_u2541__u25A4_/* $VF was: spr╁▤ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031_, sprujo, this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */());
   }

   @Override
   public String toString() {
      StringBuilder a;
      StringBuilder stringbuilder1 = a = new StringBuilder();
      String s = sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("GMA]o\t]\u000fHw");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = this.getClass().getName();
      sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder1, s, aobject);
      s = sprtny.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vsip?6~&x\u001c");
      aobject = new Object[1];
      flag = true;
      aobject[0] = super.toString();
      sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(a, s, aobject);
      int ax = 0;

      for (int j = ax; j < this.spr_u2031_.size(); j = ax) {
         s = sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("GMAw");
         aobject = new Object[1];
         flag = true;
         Object object = this.spr_u2031_.get(ax);
         ax++;
         aobject[0] = object;
         sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(a, s, aobject);
      }

      s = sprtny.spr_u2156__u201C_/* $VF was: spr⅖“ */("~&x6@xa\u001c");
      aobject = new Object[1];
      flag = true;
      aobject[0] = this.getClass().getName();
      sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(a, s, aobject);
      return a.toString();
   }

   public sprrvaa(int i) {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u250A__u2544_/* $VF was: spr┊╄ */(true);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(i);
   }

   public sprvyaa spr_u2555__u25A2_/* $VF was: spr╕▢ */(sprcyaa sprcyaa) {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         sprvyaa ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_.get(a), sprvyaa.class)).spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2583_/* $VF was: spr▃ */()
            == sprcyaa.spr_u2540_/* $VF was: spr╀ */()) {
            return ax;
         }
      }

      return null;
   }

   public sprupaa spr_u21C7__u2018_/* $VF was: spr⇇‘ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8 + this.spr_u2031_.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public int spr_u25CF__u25A2_/* $VF was: spr●▢ */(Class oclass) {
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u2031_.size(); k = ++a) {
         sprvyaa ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_.get(a), sprvyaa.class)).getClass() == oclass) {
            i++;
         }

         if (ax instanceof sprrvaa) {
            i += spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax, sprrvaa.class).spr_u25CF__u25A2_/* $VF was: spr●▢ */(oclass);
         }
      }

      return i;
   }

   public sprvyaa spr_u3028__u25A4_/* $VF was: spr〨▤ */(Class oclass) {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         if (this.spr_u2031_.get(a).getClass() == oclass) {
            return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_.get(a), sprvyaa.class);
         }
      }

      return null;
   }

   public sprrvaa() {
   }
}
