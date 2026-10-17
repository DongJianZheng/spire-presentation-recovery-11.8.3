package com.spire.presentation.packages;

public class sprkkr {
   public int spr_u00A9_;
   public String spr_u2019_;
   public sprvgr spr_u00B6_;
   public String spr_u201C_;
   public String spr_u2018_ = "";
   public String spr_u2020_;
   public String spr_u2026_;
   public int spr_u203C_;
   public String spr_u201D_;
   private static final sprusca spr_u2031_;

   public sprkkr(sprvgr sprvgr, Class<? extends Enum> oclass) {
      this(sprvgr, "");
      this.spr_u201C_ = "{" + sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */().toString().toUpperCase() + "}";
   }

   public sprkkr(sprvgr sprvgr, String s) {
      this.spr_u201C_ = "";
      this.spr_u2020_ = "0";
      this.spr_u201D_ = "";
      this.spr_u2019_ = "0";
      this.spr_u2026_ = "";
      this.spr_u00B6_ = sprvgr.spr_u201C_;
      this.spr_u201C_ = s;
      this.spr_u00B6_ = sprvgr;
      this.spr_u201D_ = "";
      this.spr_u2018_ = "";
      this.spr_u2026_ = "";
      this.spr_u2020_ = "0";
      this.spr_u2019_ = "0";
   }

   public void spr_u2554__u253F_/* $VF was: spr╔┿ */(sprair sprair) {
      if (sprair == null) {
         throw new NullPointerException("point");
      }

      this.spr_u2019_ = sprair.spr_u2557__u253D_/* $VF was: spr╗┽ */();
   }

   public sprkkr(sprhfr sprhfr) {
      this.spr_u201C_ = "";
      this.spr_u2020_ = "0";
      this.spr_u201D_ = "";
      this.spr_u2019_ = "0";
      this.spr_u2026_ = "";
      this.spr_u00B6_ = sprvgr.spr_u201C_;
      if (sprhfr != null) {
         this.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
      }
   }

   public void spr_u2326__u2540_/* $VF was: spr⌦╀ */(sprair sprair, sprvor sprvor) {
      if (sprair == null) {
         throw new NullPointerException("point");
      }

      this.spr_u2018_ = sprair.spr_u2557__u253D_/* $VF was: spr╗┽ */();
      int i = 0;

      int a;
      for (int k = a = 0; k < sprvor.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = ++a) {
         sprkkr ax;
         if ((ax = sprvor.spr_u2534_/* $VF was: spr┴ */(a)) != this
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(ax.spr_u2026__u253F_/* $VF was: spr…┿ */(), this.spr_u2018_)
            && ax.spr_u2583_/* $VF was: spr▃ */() == this.spr_u00B6_) {
            i++;
         }
      }

      this.spr_u203C_ = i;
   }

   public String spr_u2026__u253F_/* $VF was: spr…┿ */() {
      return this.spr_u2018_;
   }

   public void spr_u3028__u253E_/* $VF was: spr〨┾ */(String s) {
      if (s == null) {
         throw new NullPointerException("layoutId");
      }

      this.spr_u201D_ = s;
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "parOf";
      astring[1] = "presOf";
      astring[2] = "presParOf";
      astring[3] = "unknownRelationship";
      spr_u2031_ = new sprusca(astring);
   }

   public sprvgr spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u00B6_;
   }

   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) {
      this.spr_u2018_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("destId");
      this.spr_u203C_ = sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("destOrd", "", 0);
      this.spr_u201C_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("modelId");
      this.spr_u2020_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("parTransId", "", "0");
      this.spr_u201D_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("presId", "", "");
      this.spr_u2019_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("sibTransId", "", "0");
      this.spr_u2026_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("srcId");
      this.spr_u00A9_ = sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("srcOrd", "", 0);
      switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("type", "", "parOf"))) {
         case 0:

            this.spr_u00B6_ = sprvgr.spr_u201C_;
            return;
         case 1:
            this.spr_u00B6_ = sprvgr.spr_u2018_;
            return;
         case 2:
            this.spr_u00B6_ = sprvgr.spr_u2031_;
            return;
         case 3:
            this.spr_u00B6_ = sprvgr.spr_u203C_;
      }
   }

   public void spr_u250A__u253F_/* $VF was: spr┊┿ */(sprair sprair) {
      if (sprair == null) {
         throw new NullPointerException("point");
      }

      this.spr_u2020_ = sprair.spr_u2557__u253D_/* $VF was: spr╗┽ */();
   }

   public String spr_u253C__u253F_/* $VF was: spr┼┿ */() {
      return this.spr_u2026_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) {
      sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("modelId", this.spr_u201C_);
      sprhfr sprhfrx;
      switch (sprspr.spr_u2031_[this.spr_u00B6_.ordinal()]) {
         case 1:
            sprhfrx = sprhfr;


            sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("type", "", "parOf", "parOf");
            break;
         case 2:
            sprhfrx = sprhfr;
            sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("type", "", "presOf", "parOf");
            break;
         case 3:
            sprhfrx = sprhfr;
            sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("type", "", "presParOf", "parOf");
            break;
         case 4:
            sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("type", "", "unknownRelationship", "parOf");
         default:
            sprhfrx = sprhfr;
      }

      sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("srcId", this.spr_u2026_);
      sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("destId", this.spr_u2018_);
      sprhfr.spr_u3027__u253B_/* $VF was: spr〧┻ */("srcOrd", "", this.spr_u00A9_);
      sprhfr.spr_u3027__u253B_/* $VF was: spr〧┻ */("destOrd", "", this.spr_u203C_);
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("parTransId", "", this.spr_u2020_, "0");
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("sibTransId", "", this.spr_u2019_, "0");
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("presId", "", this.spr_u201D_, "");
   }

   public void spr_u222E__u253F_/* $VF was: spr∮┿ */(sprair sprair, sprvor sprvor) {
      if (sprair == null) {
         throw new NullPointerException("point");
      }

      this.spr_u2026_ = sprair.spr_u2557__u253D_/* $VF was: spr╗┽ */();
      int i = 0;

      int a;
      for (int k = a = 0; k < sprvor.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = ++a) {
         sprkkr ax;
         if ((ax = sprvor.spr_u2534_/* $VF was: spr┴ */(a)) != this
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(ax.spr_u253C__u253F_/* $VF was: spr┼┿ */(), this.spr_u2026_)
            && ax.spr_u2583_/* $VF was: spr▃ */() == this.spr_u00B6_) {
            i++;
         }
      }

      this.spr_u00A9_ = i;
   }
}
