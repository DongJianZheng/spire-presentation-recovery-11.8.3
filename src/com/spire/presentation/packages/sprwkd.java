package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Hashtable;

public class sprwkd {
   public static final Hashtable spr_u2021_ = new Hashtable();
   public static sprvid spr_u2022_ = new sprdjd();
   public static sprvid spr_u00AE_ = new sprbid();
   public static sprvid spr_u00A9_ = new sprind();
   public static sprvid spr_u2019_ = new sprofd();
   public static final Hashtable spr_u00B6_ = new Hashtable();
   public static sprvid spr_u201C_ = new sprved();
   public static final Hashtable spr_u2018_ = new Hashtable();
   public static sprvid spr_u2020_ = new spryhd();
   public static sprvid spr_u2026_ = new sprudd();
   public static final Hashtable spr_u203C_ = new Hashtable();
   public static sprvid spr_u201D_ = new sprzjd();
   public static sprvid spr_u2031_ = new sprfid();

   public static void spr_u2447__u21A1_/* $VF was: spr⑇↡ */(String s, sprtzd sprtzd, sprvid sprvid) {
      spr_u203C_.put(s, sprvid);
      spr_u00B6_.put(s, sprtzd);
      spr_u2021_.put(sprtzd, s);
      spr_u2018_.put(sprtzd, sprvid);
   }

   static {
      spr_u2449__u21A1_/* $VF was: spr⑉↡ */(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("$o5l\"(r/v#"), spr_u2022_);
      spr_u2447__u21A1_/* $VF was: spr⑇↡ */(sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("|mlx>1=c>"), sprcd.spr_u203C_, spr_u201D_);
      spr_u2447__u21A1_/* $VF was: spr⑇↡ */(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\"y7+~(5+"), sprcd.spr_u21A0_, spr_u2031_);
      spr_u2447__u21A1_/* $VF was: spr⑇↡ */(sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("|mlx=:;c>"), sprcd.spr_uFE3B_, spr_u2026_);
      spr_u2447__u21A1_/* $VF was: spr⑇↡ */(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\"y7(u.5+"), sprcd.spr_u232C_, spr_u2019_);
      spr_u2447__u21A1_/* $VF was: spr⑇↡ */(sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("|mlx==9c>"), sprcd.spr_u2122_, spr_u00A9_);
      spr_u2447__u21A1_/* $VF was: spr⑇↡ */(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\"y7(r,5+"), sprcd.spr_u00AC_, spr_u2020_);
      spr_u2447__u21A1_/* $VF was: spr⑇↡ */(sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("|mlx<0;z>"), sprcd.spr_u2031_, spr_u201C_);
      spr_u2447__u21A1_/* $VF was: spr⑇↡ */(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\"y7/u+5+"), sprcd.spr_u201C_, spr_u00AE_);
      spr_u246B__u21A1_/* $VF was: spr⑫↡ */(sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("_%>1="), sprcd.spr_u21A0_);
      spr_u246B__u21A1_/* $VF was: spr⑫↡ */(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jj(u."), sprcd.spr_u232C_);
      spr_u246B__u21A1_/* $VF was: spr⑫↡ */(sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("_%==9"), sprcd.spr_u00AC_);
      spr_u246B__u21A1_/* $VF was: spr⑫↡ */(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jj)\u007f."), sprcd.spr_u2031_);
      spr_u246B__u21A1_/* $VF was: spr⑫↡ */(sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("_%::>"), sprcd.spr_u201C_);
   }

   public static void spr_u246B__u21A1_/* $VF was: spr⑫↡ */(String s, sprtzd sprtzd) {
      s = sprywa.spr_u2578__u201D_/* $VF was: spr╸” */(s);
      spr_u00B6_.put(s, sprtzd);
      spr_u203C_.put(s, spr_u2018_.get(sprtzd));
   }

   public static sprfpd spr_u2507__u06E9_/* $VF was: spr┇۩ */(String s) {
      sprvid sprvid;
      return (sprvid = (sprvid)spr_u203C_.get(sprywa.spr_u2578__u201D_/* $VF was: spr╸” */(s))) == null ? null : sprvid.spr_u25D1_/* $VF was: spr◑ */();
   }

   public static String spr_u251A__u2031_/* $VF was: spr┚‱ */(sprtzd sprtzd) {
      return (String)spr_u2021_.get(sprtzd);
   }

   public static void spr_u2449__u21A1_/* $VF was: spr⑉↡ */(String s, sprvid sprvid) {
      spr_u203C_.put(s, sprvid);
   }

   public static sprfpd spr_u2046__u06E9_/* $VF was: spr⁆۩ */(sprtzd sprtzd) {
      sprvid sprvid;
      return (sprvid = (sprvid)spr_u2018_.get(sprtzd)) == null ? null : sprvid.spr_u25D1_/* $VF was: spr◑ */();
   }

   public static Enumeration spr_u2542__u2019_/* $VF was: spr╂’ */() {
      return spr_u203C_.keys();
   }

   public static sprtzd spr_u215B__u2031_/* $VF was: spr⅛‱ */(String s) {
      return (sprtzd)spr_u00B6_.get(sprywa.spr_u2578__u201D_/* $VF was: spr╸” */(s));
   }

   public static sprpib spr_u2539__u06E9_(sprpib arg0) {
      return spr_u00A9__u21A1_(arg0);
   }

   public static sprpib spr_u2242__u21A1_(sprpib arg0, sprllb arg1) {
      return spr_u258A__u06E9_(arg0, arg1);
   }

   private static com.spire.presentation.packages.sprpib spr_u00A9__u21A1_(com.spire.presentation.packages.sprpib arg0) {
      return arg0;
   }

   private static com.spire.presentation.packages.sprpib spr_u258A__u06E9_(com.spire.presentation.packages.sprpib arg0, com.spire.presentation.packages.sprllb arg1) {
      com.spire.presentation.packages.sprsib recoveredValue0 = ((com.spire.presentation.packages.sprpib)(arg0)).spr_u2042__u203C_();
      com.spire.presentation.packages.sprxpb recoveredValue2 = new com.spire.presentation.packages.sprxpb((com.spire.presentation.packages.sprpib)(arg0), (com.spire.presentation.packages.sprllb)(arg1));
      com.spire.presentation.packages.sprsib recoveredValue3 = ((com.spire.presentation.packages.sprsib)(recoveredValue0)).spr_u2327__u2031_((com.spire.presentation.packages.sprcb)(recoveredValue2));
      com.spire.presentation.packages.sprpib recoveredValue4 = ((com.spire.presentation.packages.sprsib)(recoveredValue3)).spr_u2447__u203B_();
      return (com.spire.presentation.packages.sprpib)(recoveredValue4);
   }
}
