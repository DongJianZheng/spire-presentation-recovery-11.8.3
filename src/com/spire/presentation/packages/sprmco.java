package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprmco {
   private boolean spr_u203C_;
   private sprvrx spr_u201D_ = new sprvrx();
   private static String spr_u2031_ = new StringBuilder()
      .insert(0, System.getenv(sprznj.spr_u2156__u201C_/* $VF was: spr⅖“ */("YU]")))
      .append("\\")
      .append(sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */().toString())
      .append("\\")
      .toString();

   public void spr_u2154__u250E_/* $VF was: spr⅔┎ */(byte[] abyte, String s) {
      if (abyte != null) {
         if (this.spr_u203C_) {
            sprigja sprigja;
            if (!(sprigja = new sprzdja(new StringBuilder().insert(0, spr_u2031_).append(s).toString()).spr_u251C__u2535_/* $VF was: spr├┵ */()).spr_u00B6__u2512_/* $VF was: spr¶┒ */()) {
               sprigja.spr_u2447__u203B_/* $VF was: spr⑇※ */();
            }

            sprgfja sprgfja;
            (sprgfja = new sprgfja(new StringBuilder().insert(0, spr_u2031_).append(s).toString(), 2, 3, 1)).spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
            sprfdo sprfdo = new sprfdo(sprgfja, s);
            this.spr_u201D_.add(sprfdo);
         } else {
            sprpdja sprpdja = new sprpdja(abyte);
            sprfdo sprfdox = new sprfdo(sprpdja, s);
            this.spr_u201D_.add(sprfdox);
         }
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2510__u250E_/* $VF was: spr┐┎ */().iterator();

      while (iterator1.hasNext()) {
         sprfdo sprfdo = (sprfdo)iterator.next();
         iterator1 = iterator;
         sprfdo.spr_u25D1__u250D_/* $VF was: spr◑┍ */().spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         sprfdo.spr_u25D1__u250D_/* $VF was: spr◑┍ */().dispose();
      }

      this.spr_u2510__u250E_/* $VF was: spr┐┎ */().clear();
      if (this.spr_u203C_) {
         sprsyia.spr_u2327__u2326__uFEFF__u2014_/* $VF was: spr⌧⌦﻿— */(spr_u2031_, true);
      }
   }

   public void spr_u2339__u250E_/* $VF was: spr⌹┎ */(boolean i) {
      if (i) {
         sprsyia.spr_u3181__u2326__uFEFF__u2014_/* $VF was: sprㆁ⌦﻿— */(spr_u2031_);
      }

      this.spr_u203C_ = (boolean)i;
   }

   public byte[] spr_u2155__u250E_/* $VF was: spr⅕┎ */(sprnco sprnco) {
      return sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2557__u2513_/* $VF was: spr╗┓ */(sprnco.spr_u2505__u250E_/* $VF was: spr┅┎ */().spr_u2449__u253B_/* $VF was: spr⑉┻ */());
   }

   public void spr_u2326__u250E_/* $VF was: spr⌦┎ */(sprnco sprnco, String s) {
      if (sprnco != null) {
         sprywq sprywqx;
         sprywq sprywq;
         if ((sprywqx = sprnco.spr_u2505__u250E_/* $VF was: spr┅┎ */().spr_u25D0__u253A_/* $VF was: spr◐┺ */()) == null) {
            sprnco = (sprnco)sprnco.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
            sprywq = sprywqx = new sprywq();
         } else if (sprywqx.spr_u252F__u253B_/* $VF was: spr┯┻ */() != null) {
            sprywqx.spr_u2538__u253B_/* $VF was: spr┸┻ */(sprywqx.spr_u252F__u253B_/* $VF was: spr┯┻ */());
            sprywq = sprywqx;
         } else {
            sprwtga sprwtga = sprywqx.spr_u203C__u253B_/* $VF was: spr‼┻ */("1.0", "UTF-8", null);
            sprywq = sprywqx;
            sprywqx.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprwtga);
         }

         sprywq.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprnco.spr_u2505__u250E_/* $VF was: spr┅┎ */());
         if (this.spr_u203C_) {
            sprigja sprigja;
            if (!(sprigja = new sprzdja(new StringBuilder().insert(0, spr_u2031_).append(s).toString()).spr_u251C__u2535_/* $VF was: spr├┵ */()).spr_u00B6__u2512_/* $VF was: spr¶┒ */()) {
               sprigja.spr_u2447__u203B_/* $VF was: spr⑇※ */();
            }

            sprgfja sprgfja = new sprgfja(new StringBuilder().insert(0, spr_u2031_).append(s).toString(), 2, 3, 1);
            sprywqx.spr_uFE34__u00AC_/* $VF was: spr︴¬ */(sprgfja);
            sprfdo sprfdo = new sprfdo(sprgfja, s);
            this.spr_u201D_.add(sprfdo);
         } else {
            sprpdja sprpdja = new sprpdja();
            sprywqx.spr_uFE34__u00AC_/* $VF was: spr︴¬ */(sprpdja);
            sprfdo sprfdox = new sprfdo(sprpdja, s);
            this.spr_u201D_.add(sprfdox);
         }
      }
   }

   public sprvrx spr_u2510__u250E_/* $VF was: spr┐┎ */() {
      return this.spr_u201D_;
   }

   public sprnco spr_u252A__u250E_/* $VF was: spr┪┎ */(spreen spreen) {
      sprywq sprywq;
      (sprywq = new sprywq()).spr_u25D1__u251F_/* $VF was: spr◑┟ */(spreen);
      return new sprnco(sprywq.spr_u252F__u253B_/* $VF was: spr┯┻ */());
   }
}
