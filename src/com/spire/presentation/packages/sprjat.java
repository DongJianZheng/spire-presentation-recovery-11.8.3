package com.spire.presentation.packages;

import java.util.Iterator;

public class sprjat extends sprvzs {
   private String spr_u201C_;
   private String spr_u2018_;
   private sprvrx<sprvqu> spr_u2020_;
   private String spr_u2026_;
   private spriru spr_u203C_;
   private static final sprusca spr_u201D_;
   public sprots spr_u2031_;

   public void spr_u2532__u2555_/* $VF was: spr┲╕ */(String s) {
      this.spr_u201C_ = s;
   }

   public void spr_u2158__u2555_/* $VF was: spr⅘╕ */(String s) {
      this.spr_u2026_ = s;
   }

   public void spr_u2327__u2554_/* $VF was: spr⌧╔ */(spriru spriru) {
      this.spr_u203C_ = spriru;
   }

   public spriru spr_u2030__u2554_/* $VF was: spr‰╔ */() {
      return this.spr_u203C_;
   }

   public String spr_u2510__u2555_/* $VF was: spr┐╕ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */("ax", s1, "http://schemas.microsoft.com/office/2006/activeX");
      if (sprnmga.spr_u3027__u2018_/* $VF was: spr〧‘ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships") == null) {
         sprnmga.spr_u2532__u25A8_/* $VF was: spr┲▨ */("xmlns", "r", null, "http://schemas.openxmlformats.org/officeDocument/2006/relationships");
      }

      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("ax:classid", this.spr_u201C_);
      if (this.spr_u2018_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("license", this.spr_u2018_);
      }

      if (this.spr_u2026_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("r:id", this.spr_u2026_);
      }

      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("ax:persistence", sprxju.spr_u250F__u2578_/* $VF was: spr┏╸ */(this.spr_u203C_));

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2020_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprvqu)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("ax", sprnmga, "ocxPr");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprjat() {
   }

   public void spr_u2243__u2554_/* $VF was: spr≃╔ */(String s) {
      this.spr_u2018_ = s;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u203C_ = spriru.spr_u2026_;
      this.spr_u2020_ = new sprvrx<>();
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         while (i != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */()) {
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15 && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)) {
               break;
            }

            i = 0;
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     sprvqu sprvqu = new sprvqu(sprlnga);
                     this.spr_u2020_.add(sprvqu);
                     break;
                  default:
                     sprlnga.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
                     i = 1;
               }
            }
         }
      }
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2031_ = new sprlus(this);
   }

   public String spr_u2589__u2555_/* $VF was: spr▉╕ */() {
      return this.spr_u2018_;
   }

   public sprjat(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprvqu[] spr_u2506__u2555_/* $VF was: spr┆╕ */() {
      sprvrx sprvrx = this.spr_u2020_;
      sprvqu[] asprvqu = new sprvqu[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprvqu[])sprvrx.toArray(asprvqu);
   }

   public String spr_u254B__u2556_/* $VF was: spr╋╖ */() {
      return this.spr_u201C_;
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "ocxPr";
      astring[1] = "classid";
      astring[2] = "license";
      astring[3] = "r:id";
      astring[4] = "persistence";
      spr_u201D_ = new sprusca(astring);
   }


       private void spr_u322E__u20DE__u2556_(sprlnga reader) throws Exception {
           sprlnga sprlnga2 = reader;
           sprlnga sprlnga3 = sprlnga2;
           String a = sprlnga2.spr_u25A0__u250E_();
           block6: while (true) {
               if (!sprlnga3.spr_u252D__u2542_()) {
                   reader.spr_u2042__u2542_();
                   return;
               }
               if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                   sprlnga3 = reader;
                   continue;
               }
               sprlnga sprlnga4 = reader;
               switch (spr_u201D_.spr_u2327__u2157_(sprraia.spr_u25A5__u21C6__uFEFF__u2014_((String)sprlnga4.spr_u2525__u2018_(sprlnga4.spr_u258D__u250F_()), (String)a) ? reader.spr_u25A7__u253B_() : reader.spr_u232D__uFEFF__u2014_())) {
                   case 1: {
                       this.spr_u201C_ = reader.spr_u2540_();
                       sprlnga3 = reader;
                       continue block6;
                   }
                   case 2: {
                       this.spr_u2018_ = reader.spr_u2540_();
                       sprlnga3 = reader;
                       continue block6;
                   }
                   case 3: {
                       this.spr_u2026_ = reader.spr_u2540_();
                       sprlnga3 = reader;
                       continue block6;
                   }
                   case 4: {
                       this.spr_u203C_ = sprxju.spr_u251E__u2512_((String)reader.spr_u2540_());
                       sprlnga3 = reader;
                       continue block6;
                   }
               }
               break;
           }
           throw new Exception(new StringBuilder().insert(0, sprywc.spr_u2156__u201C_((String)"#z\u001dz\u0019c\u00184\u0017`\u0002f\u001fv\u0003`\u00134T")).append(reader.spr_u232D__uFEFF__u2014_()).append(sprdtq.spr_u2156__u201C_((String)"\u0013")).toString());
       }

   public static com.spire.presentation.packages.sprvqu spr_u2021__u2555_(com.spire.presentation.packages.sprjat arg0) {
      com.spire.presentation.packages.sprvqu recoveredValue0 = arg0.spr_u2505__u2555_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprvqu spr_u2505__u2555_() {
      com.spire.presentation.packages.sprvqu recoveredValue1 = new com.spire.presentation.packages.sprvqu();
      com.spire.presentation.packages.sprvqu recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2020_;
      boolean recoveredValue4 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).add((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprvqu)(recoveredValue2);
   }
}
