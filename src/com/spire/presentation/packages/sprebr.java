package com.spire.presentation.packages;

public class sprebr extends sprbgr {
   private static sprvqz spr_u00A9_;
   public float spr_u2019_;
   public sprtmr spr_u00B6_;
   private static sprvqz spr_u201C_;
   public sprjkr spr_u2018_;
   public String spr_u2020_;
   public sprrjr spr_u2026_;
   public float spr_u203C_;
   private static sprvqz spr_u201D_;
   public float spr_u2031_ = Float.NaN;

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) {
      sprebr sprebr;
      if (Float.isNaN(this.spr_u203C_)) {
         sprebr = this;
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("fact", "NaN");
      } else if (sprpaia.spr_u2517__u222B__uFEFF__u2014_/* $VF was: spr┗∫﻿— */(this.spr_u203C_)) {
         sprebr = this;
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("fact", sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("U_Z"));
      } else {
         sprhfr.spr_u2156__u253A_/* $VF was: spr⅖┺ */("fact", "", this.spr_u203C_, Float.NaN);
         sprebr = this;
      }

      if (Float.isNaN(sprebr.spr_u2031_)) {
         sprebr = this;
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("max", "NaN");
      } else if (sprssja.spr_u2159__u233C__uFEFF__u2014_/* $VF was: spr⅙⌼﻿— */(this.spr_u2031_)) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("max", sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("T_["));
         sprebr = this;
      } else {
         sprhfr.spr_u2156__u253A_/* $VF was: spr⅖┺ */("max", "", this.spr_u2031_, Float.NaN);
         sprebr = this;
      }

      sprhfr sprhfrx;
      if (Float.isNaN(sprebr.spr_u2019_)) {
         sprhfrx = sprhfr;
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("val", "NaN");
      } else if (sprssja.spr_u2159__u233C__uFEFF__u2014_/* $VF was: spr⅙⌼﻿— */(this.spr_u2031_)) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("val", sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("U_Z"));
         sprhfrx = sprhfr;
      } else {
         sprhfr.spr_u2156__u253A_/* $VF was: spr⅖┺ */("val", "", this.spr_u2019_, Float.NaN);
         sprhfrx = sprhfr;
      }

      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u201D_, "for", "", this.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("forName", "", this.spr_u2020_, "");
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u00A9_, "ptType", "", this.spr_u2018_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u201C_, "type", "", this.spr_u2026_.spr_u2540_/* $VF was: spr╀ */(), -1);
   }

   public sprebr(sprhfr sprhfr) {
      this.spr_u2019_ = Float.NaN;
      this.spr_u2020_ = "";
      this.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) {
      String a = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("fact", "", "0").toLowerCase();
      sprhfr sprhfrx;
      if (sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("sps").equals(a)) {
         sprhfrx = sprhfr;
         this.spr_u203C_ = Float.NaN;
      } else if (sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u007fz").equals(a)) {
         sprhfrx = sprhfr;
         this.spr_u203C_ = Float.POSITIVE_INFINITY;
      } else {
         this.spr_u203C_ = (float)spruwga.spr_u2120__u2530_/* $VF was: spr℠┰ */(a);
         sprhfrx = sprhfr;
      }

      a = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("max", "", "NaN").toLowerCase();
      if (sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("sps").equals(a)) {
         sprhfrx = sprhfr;
         this.spr_u2031_ = Float.NaN;
      } else if (sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u007fz").equals(a)) {
         this.spr_u2031_ = Float.POSITIVE_INFINITY;
         sprhfrx = sprhfr;
      } else {
         this.spr_u2031_ = (float)spruwga.spr_u2120__u2530_/* $VF was: spr℠┰ */(a);
         sprhfrx = sprhfr;
      }

      a = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("val", "", "NaN").toLowerCase();
      sprebr sprebr;
      if (sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("sps").equals(a)) {
         sprebr = this;
         this.spr_u2019_ = Float.NaN;
      } else if (sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u007fz").equals(a)) {
         this.spr_u2019_ = Float.POSITIVE_INFINITY;
         sprebr = this;
      } else {
         this.spr_u2019_ = (float)spruwga.spr_u2120__u2530_/* $VF was: spr℠┰ */(a);
         sprebr = this;
      }

      sprebr.spr_u00B6_ = sprtmr.spr_u21C6__u253F_/* $VF was: spr⇆┿ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201D_, "for", "", -1));
      this.spr_u2020_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("forName", "", "");
      this.spr_u2018_ = sprjkr.spr_u2524__u253F_/* $VF was: spr┤┿ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u00A9_, "ptType", "", -1));
      this.spr_u2026_ = sprrjr.spr_u222D__u2541_/* $VF was: spr∭╁ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201C_, "type", "", -1));
   }

   static {
      String[] astring = new String[10];
      boolean flag = true;
      astring[0] = "all";
      astring[1] = "asst";
      astring[2] = "doc";
      astring[3] = "node";
      astring[4] = "nonAsst";
      astring[5] = "nonNorm";
      astring[6] = "norm";
      astring[7] = "parTrans";
      astring[8] = "pres";
      astring[9] = "sibTrans";
      spr_u00A9_ = new sprvqz(astring);
      astring = new String[64];
      flag = true;
      astring[0] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("pqxz\u007fRw{");
      astring[1] = "b";
      astring[2] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~t{\\}c{");
      astring[3] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("sxvMpy");
      astring[4] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("sy\u007fxUubh");
      astring[5] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\\|cz");
      astring[6] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("sSwz");
      astring[7] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("rr\u007fsUtbi");
      astring[8] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("rhcD");
      astring[9] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("~eoIRw{");
      astring[10] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("rhcE");
      astring[11] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("~eoHRw{");
      astring[12] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("uupq");
      astring[13] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u007fy\\|cz");
      astring[14] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("truLpx");
      astring[15] = "h";
      astring[16] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\\cU");
      astring[17] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ySwz");
      astring[18] = "l";
      astring[19] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\\|cz");
      astring[20] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("}Swz");
      astring[21] = "none";
      astring[22] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("aoxpWr\u007fiBg");
      astring[23] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("lhnp]r\u007feNphxs");
      astring[24] = "r";
      astring[25] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\\|cz");
      astring[26] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("cSwz");
      astring[27] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("nt~Wr\u007fiBg");
      astring[28] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("byrOx~Bl");
      astring[29] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("nx\u007fBm");
      astring[30] = "sp";
      astring[31] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("oey|Hyurw");
      astring[32] = "t";
      astring[33] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\\|cz");
      astring[34] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("eSwz");
      astring[35] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("hbxc\\");
      astring[36] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ibyc^");
      astring[37] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("hbxc^");
      astring[38] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ibycX");
      astring[39] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("hbxcX");
      astring[40] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ibycZ");
      astring[41] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("hbxcZ");
      astring[42] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ibycT");
      astring[43] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("hbxcT");
      astring[44] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ibycV");
      astring[45] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("hbxcV");
      astring[46] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ibycP");
      astring[47] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("hbxcP");
      astring[48] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ibycR");
      astring[49] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("hbxcR");
      astring[50] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ibycL");
      astring[51] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("hbxcL");
      astring[52] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ibycN");
      astring[53] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("hbxcN");
      astring[54] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ibycH");
      astring[55] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("hbxcH");
      astring[56] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ibycJ");
      astring[57] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("hbxcJ");
      astring[58] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ibycD");
      astring[59] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("hbxcD");
      astring[60] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ibycF");
      astring[61] = "w";
      astring[62] = sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\cU");
      astring[63] = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("fSwz");
      spr_u201C_ = new sprvqz(astring);
      astring = new String[3];
      flag = true;
      astring[0] = "ch";
      astring[1] = "des";
      astring[2] = "self";
      spr_u201D_ = new sprvqz(astring);
   }
}
