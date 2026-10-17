package com.spire.presentation.packages;

public class sprrlia implements sprhma {
   private sprhma spr_u201D_;
   private spralq spr_u2031_ = new spralq();

   @Override
   public sprhma spr_u2504__u2018_/* $VF was: spr┄‘ */() {
      return this.spr_u201D_;
   }

   public void spr_u2121__u222D__uFEFF__u2014_/* $VF was: spr℡∭﻿— */(sprvfia sprvfia, sprpjia sprpjia, sprvla sprvla) {
      if (sprvfia != null && sprvla != null) {
         String[] astring1 = new String[3];
         boolean flag = true;
         astring1[0] = sprvfia.spr_u2551__u250C_/* $VF was: spr║┌ */();
         astring1[1] = "#";
         astring1[2] = sprpjia.toString();
         String s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1);
         if (this.spr_u2031_.containsKey(s)) {
            String[] astring = new String[3];
            boolean flag1 = true;
            astring[0] = sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("cyQ,P+M>C-GyD6Py");
            astring[1] = sprvfia.spr_u2551__u250C_/* $VF was: spr║┌ */();
            astring[2] = sprrbia.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\r\b\u001e\u0001\r\u0000\u0015D\t\u001c\u0005\u0017\u0018\u0017B");
            throw new sprquha(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
         }

         this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, sprvla);
      } else {
         throw new sprkyja(sprrbia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u0011\u0000\bL\u0016\t\u0002\t\u0016\t\n\u000f\u0001B"));
      }
   }

   public void spr_u2446__u222D__uFEFF__u2014_/* $VF was: spr⑆∭﻿— */(sprvfia sprvfia, sprpjia sprpjia) {
      if (sprvfia == null) {
         throw new sprkyja(sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("-[)GyK*\u00027W5Nw"));
      }

      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = sprvfia.spr_u2551__u250C_/* $VF was: spr║┌ */();
      astring[1] = "#";
      astring[2] = sprpjia.toString();
      String s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
      this.spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
   }

   @Override
   public void spr_u2547__u2019_/* $VF was: spr╇’ */(sprhma sprhma) {
      if (sprhma == null) {
         throw new sprkyja(sprrbia.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0001\u0000\u0001\u000f\u0010\u0003\u0016L\r\u001fD\u0002\u0011\u0000\bB"));
      }

      if (this.spr_u201D_ != null) {
         sprhma.spr_u2547__u2019_/* $VF was: spr╇’ */(this.spr_u201D_);
      }

      this.spr_u201D_ = sprhma;
   }

   public sprrlia() {
      this.spr_u201D_ = null;
   }

   @Override
   public sprvla spr_u2555__u2018_/* $VF was: spr╕‘ */(sprvfia sprvfia, sprpjia sprpjia, sprhma[] asprhma) {
      if (sprvfia == null) {
         throw new sprkyja(sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("-[)GyK*\u00027W5Nw"));
      }

      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = sprvfia.spr_u2551__u250C_/* $VF was: spr║┌ */();
      astring[1] = "#";
      astring[2] = sprpjia.toString();
      String s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
      sprvla sprvla;
      if ((sprvla = (sprvla)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s)) != null) {
         asprhma[0] = this;
         return sprvla;
      }

      if (this.spr_u201D_ != null) {
         return this.spr_u201D_.spr_u2555__u2018_/* $VF was: spr╕‘ */(sprvfia, sprpjia.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), asprhma);
      }

      asprhma[0] = null;
      return null;
   }
}
