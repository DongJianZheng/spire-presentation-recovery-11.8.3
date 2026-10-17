package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

public class spraud {
   private static final Map spr_u2026_ = new HashMap();
   private static final Map spr_u203C_ = new HashMap();
   public static final spraud spr_u201D_ = new spraud();
   private static final Map spr_u2031_ = new HashMap();

   public spro spr_u215E__u21A1_/* $VF was: spr⅞↡ */(sprtzd sprtzd, sprere sprere) {
      if (sprere != null) {
         ArrayList arraylist = new ArrayList(sprere.spr_u2339_/* $VF was: spr⌹ */());
         Enumeration enumeration = sprere.spr_u2532__u222B_/* $VF was: spr┲∫ */();

         while (enumeration.hasMoreElements()) {
            sprvva sprvva;
            spryte spryte;
            if ((sprvva = ((spra)enumeration.nextElement()).spr_u201C_/* $VF was: spr“ */()) instanceof spryte
               && (spryte = com.spire.presentation.packages.spryte.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva)).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 1) {
               sprhue sprhue = com.spire.presentation.packages.sprhue.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false);
               if (sprtzd.equals(sprhue.spr_u00AE__u222B_/* $VF was: spr®∫ */())) {
                  arraylist.add(sprhue.spr_u2154__uFE3B_/* $VF was: spr⅔︻ */());
               }
            }
         }

         return new sprltd(arraylist);
      } else {
         return new sprltd(new ArrayList());
      }
   }

   public void spr_u2532__u21A1_/* $VF was: spr┲↡ */(sprtzd sprtzd, String s) {
      spr_u2026_.put(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */(), s);
   }

   public String spr_u2527__u21A1_/* $VF was: spr┧↡ */(String s) {
      String s1;
      return (s1 = (String)spr_u2031_.get(s)) != null ? s1 : s;
   }

   public void spr_u232C__u21A0_/* $VF was: spr⌬↠ */(sprtzd sprtzd, String s) {
      spr_u2031_.put(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */(), s);
   }

   private static void spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprtzd key, String digest, String algorithm) {
      String name = key.spr_u2539__u2018_/* $VF was: spr┹‘ */();
      spr_u2026_.put(name, digest);
      spr_u2031_.put(name, algorithm);
   }

   static {
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprdg.spr_u2031_, sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("V]D'7!"), "DSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprdg.spr_u2026_, "SHA256", "DSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprdg.spr_u232C_, "SHA384", "DSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprdg.spr_u2023_, "SHA512", "DSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprdh.spr_u2026_, "SHA1", "DSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprdh.spr_u2031_, sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u00148"), "RSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprdh.spr_u201D_, sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("XA!"), "RSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprdh.spr_u2019_, "MD5", "RSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprdh.spr_u00B6_, "SHA1", "RSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprm.spr_u2476_, sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0014>"), "RSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprm.spr_uFE3C_, sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("XA!"), "RSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprm.spr_u2030_, "MD5", "RSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprm.spr_u233E_, "SHA1", "RSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprm.spr_u2326_, sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003D\u0011>b8"), "RSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprm.spr_u2506_, "SHA256", "RSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprm.spr_u2506__uFEFF__u2014_, "SHA384", "RSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprm.spr_u2122_, "SHA512", "RSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprtk.spr_u2031_, "SHA1", sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("PFQVT"));
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprtk.spr_u2242_, sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003D\u0011>b8"), sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("PFQVT"));
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprtk.spr_u2018_, "SHA256", sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0013H\u0003M"));
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprtk.spr_u21C6_, "SHA384", sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("PFQVT"));
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprtk.spr_u250B_, "SHA512", sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0013H\u0003M"));
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprtk.spr_u2021_, "SHA1", "DSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprmg.spr_uFE3C_, "SHA1", sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("PFQVT"));
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprmg.spr_u2013_, sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003D\u0011>b8"), sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("PFQVT"));
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprmg.spr_u2026_, "SHA256", sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0013H\u0003M"));
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprmg.spr_u00AE_, "SHA384", sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("PFQVT"));
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprmg.spr_u00AC_, "SHA512", sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0013H\u0003M"));
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprmg.spr_u2018_, "SHA1", "RSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprmg.spr_u00B6_, "SHA256", "RSA");
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprmg.spr_u203C_, "SHA1", sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("WFDtkqHRC$"));
      spr_u2157__u21A1_/* $VF was: spr⅗↡ */(sprmg.spr_u2031_, "SHA256", sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002_\u0011m>h\u001dK\u0016="));
      spr_u2031_.put(sprtk.spr_u2327_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "DSA");
      spr_u2031_.put(sprm.spr_u2523_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "RSA");
      spr_u2031_.put(spryk.spr_u2122_, "RSA");
      spr_u2031_.put(sprs.spr_u257A_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "RSA");
      spr_u2031_.put(sprtxd.spr_uFEFF__u2014_, sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("WFDtkqHRC$"));
      spr_u2031_.put(sprji.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017C\u0003Xc8a<"));
      spr_u2031_.put(sprji.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "ECGOST3410");
      spr_u2031_.put(sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("4;6;3;4;1;4;0-1,+$+#+'"), "ECGOST3410");
      spr_u2031_.put(sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\"c\"f\"a\"d\"a\"e4d5~=~=~9"), sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("BZVA6!4%"));
      spr_u2031_.put(sprji.spr_u00A7_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "ECGOST3410");
      spr_u2031_.put(sprji.spr_uFE3C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017C\u0003Xc8a<"));
      spr_u2026_.put(sprm.spr_u252E__uFEFF__u2014_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("XA'"));
      spr_u2026_.put(sprm.spr_u251F_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u00148"));
      spr_u2026_.put(sprm.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "MD5");
      spr_u2026_.put(sprdh.spr_u00A9_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "SHA1");
      spr_u2026_.put(sprdg.spr_uFE34_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("V]D'7!"));
      spr_u2026_.put(sprdg.spr_u201C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "SHA256");
      spr_u2026_.put(sprdg.spr_u00B6_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "SHA384");
      spr_u2026_.put(sprdg.spr_u2122_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "SHA512");
      spr_u2026_.put(spryk.spr_u2030_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0019\\\u0015A\u0014=b4"));
      spr_u2026_.put(spryk.spr_u2018_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "RIPEMD160");
      spr_u2026_.put(spryk.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("GLE@XA'0#"));
      spr_u2026_.put(sprji.spr_u2023_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017C\u0003Xc8a="));
      spr_u2026_.put(sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("4;6;3;4;1;4;0-1,+$+'+$"), sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017C\u0003Xc8a="));
      Map map = spr_u203C_;
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "SHA-1";
      map.put("SHA1", astring);
      map = spr_u203C_;
      String s = sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("V]D'7!");
      astring = new String[1];
      flag = true;
      astring[0] = "SHA-224";
      map.put(s, astring);
      map = spr_u203C_;
      astring = new String[1];
      flag = true;
      astring[0] = "SHA-256";
      map.put("SHA256", astring);
      map = spr_u203C_;
      astring = new String[1];
      flag = true;
      astring[0] = "SHA-384";
      map.put("SHA384", astring);
      map = spr_u203C_;
      astring = new String[1];
      flag = true;
      astring[0] = "SHA-512";
      map.put("SHA512", astring);
   }

   public spro spr_u258D__u21A1_/* $VF was: spr▍↡ */(sprere sprere) {
      if (sprere != null) {
         ArrayList arraylist = new ArrayList(sprere.spr_u2339_/* $VF was: spr⌹ */());
         Enumeration enumeration = sprere.spr_u2532__u222B_/* $VF was: spr┲∫ */();

         while (enumeration.hasMoreElements()) {
            sprvva sprvva;
            if ((sprvva = ((spra)enumeration.nextElement()).spr_u201C_/* $VF was: spr“ */()) instanceof sprbne) {
               arraylist.add(new sprcyd(sprcge.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva)));
            }
         }

         return new sprltd(arraylist);
      } else {
         return new sprltd(new ArrayList());
      }
   }

   public spro spr_u2592__u21A1_/* $VF was: spr▒↡ */(sprere sprere) {
      if (sprere != null) {
         ArrayList arraylist = new ArrayList(sprere.spr_u2339_/* $VF was: spr⌹ */());
         Enumeration enumeration = sprere.spr_u2532__u222B_/* $VF was: spr┲∫ */();

         while (enumeration.hasMoreElements()) {
            sprvva sprvva;
            if ((sprvva = ((spra)enumeration.nextElement()).spr_u201C_/* $VF was: spr“ */()) instanceof spryte) {
               arraylist.add(new sproqd(sprnfe.spr_u2531__u201C_/* $VF was: spr┱“ */(((spryte)sprvva).spr_u2514__u2022_/* $VF was: spr└• */())));
            }
         }

         return new sprltd(arraylist);
      } else {
         return new sprltd(new ArrayList());
      }
   }

   public spro spr_u2536__u21A0_/* $VF was: spr┶↠ */(sprere sprere) {
      if (sprere != null) {
         ArrayList arraylist = new ArrayList(sprere.spr_u2339_/* $VF was: spr⌹ */());
         Enumeration enumeration = sprere.spr_u2532__u222B_/* $VF was: spr┲∫ */();

         while (enumeration.hasMoreElements()) {
            sprvva sprvva;
            if ((sprvva = ((spra)enumeration.nextElement()).spr_u201C_/* $VF was: spr“ */()) instanceof sprbne) {
               arraylist.add(new spreud(sproje.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva)));
            }
         }

         return new sprltd(arraylist);
      } else {
         return new sprltd(new ArrayList());
      }
   }

   public sprije spr_u2525__u21A1_/* $VF was: spr┥↡ */(sprije sprije) {
      return sprije.spr_u25D1_/* $VF was: spr◑ */() == null ? new sprije(sprije.spr_u250F_/* $VF was: spr┏ */(), sprume.spr_u201D_) : sprije;
   }
}
