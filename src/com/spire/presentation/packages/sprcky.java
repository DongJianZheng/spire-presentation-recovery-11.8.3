package com.spire.presentation.packages;

@sprtea
public class sprcky {
   private static String spr_u2026_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
   private static String spr_u203C_ = "http://schemas.openxmlformats.org/drawingml/2006/main";
   private static final sprusca spr_u201D_;
   private static String spr_u2031_ = "http://schemas.openxmlformats.org/presentationml/2006/main";

   public static sprsuga spr_u252F__u258E_/* $VF was: spr┯▎ */(sprywq sprywq, String s, String s1) {
      sprsuga sprsuga = sprywq.spr_u250E__u253B_/* $VF was: spr┎┻ */(s);
      sprsuga.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s1);
      return sprsuga;
   }

   public static sprkgr spr_u201D__u258F_/* $VF was: spr”▏ */(sprkgr sprkgr, String s, String s1, sprnyja[] asprnyja) {
      sprkgr sprkgrx;
      sprkgr.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprkgrx = spr_u246B__u258F_/* $VF was: spr⑫▏ */(sprkgr.spr_u25D0__u253A_/* $VF was: spr◐┺ */(), s, s1, asprnyja));
      return sprkgrx;
   }

   public static float spr_u2155__u258E_/* $VF was: spr⅕▎ */(long i) {
      return sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u2243__u2447__uFEFF__u2014_/* $VF was: spr≃⑇﻿— */(i), 0);
   }

   public static sprkgr spr_u2510__u258F_/* $VF was: spr┐▏ */(sprywq sprywq, String s, String s1) {
      return sprywq.spr_u25D1__u253B_/* $VF was: spr◑┻ */(1, s1, s, spr_u257C__u258E_/* $VF was: spr╼▎ */(s1));
   }

   public static sprkgr spr_u246B__u258F_/* $VF was: spr⑫▏ */(sprywq sprywq, String s, String s1, sprnyja[] asprnyja) {
      sprkgr sprkgr = spr_u2510__u258F_/* $VF was: spr┐▏ */(sprywq, s, s1);
      spr_u250F__u258E_/* $VF was: spr┏▎ */(sprkgr, asprnyja);
      return sprkgr;
   }

   public static void spr_u250F__u258E_/* $VF was: spr┏▎ */(sprkgr sprkgr, sprnyja[] asprnyja) {
      sprnyja[] a = asprnyja;
      int i = asprnyja.length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         sprnyja sprnyja = a[ax];
         sprntga sprntga = sprkgr.spr_u2042_/* $VF was: spr⁂ */();
         sprywq sprywq = sprkgr.spr_u25D0__u253A_/* $VF was: spr◐┺ */();
         String s = (String)sprnyja.getKey();
         Object object = sprnyja.getValue();
         ax++;
         sprntga.spr_u25D1__u06E9__uFEFF__u2014_/* $VF was: spr◑۩﻿— */(spr_u252F__u258E_/* $VF was: spr┯▎ */(sprywq, s, (String)object));
      }
   }

   public static String spr_u215B__u258E_/* $VF was: spr⅛▎ */(String s) {
      return s.replace(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("J"), "");
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "a";
      astring[1] = "r";
      astring[2] = "p";
      spr_u201D_ = new sprusca(astring);
   }

   public static sprkgr spr_u2444__u258E_/* $VF was: spr⑄▎ */(sprywq sprywq, String s) {
      return spr_u2510__u258F_/* $VF was: spr┐▏ */(sprywq, s, "p");
   }

   public static sprlnga spr_u215B__u258D_/* $VF was: spr⅛▍ */(sprywq sprywq) throws Exception {
      spriez spriez = new sprihja(sprywq.spr_u2157__u253A_/* $VF was: spr⅗┺ */());

      try {
         return sprlnga.spr_u2013__u2031__uFEFF__u2014_/* $VF was: spr–‱﻿— */(spriez);
      } finally {
         if (spriez != null) {
            spriez.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }


    private static  String spr_u257C__u258E_(String ns) {
        switch (spr_u201D_.spr_u2327__u2157_(ns)) {
            case 0: {
                return spr_u203C_;
            }
            case 1: {
                return spr_u2026_;
            }
            case 2: {
                return spr_u2031_;
            }
        }
        return "";
    }
}
