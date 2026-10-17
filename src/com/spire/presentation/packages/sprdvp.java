package com.spire.presentation.packages;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public final class sprdvp {
   private static final DateFormat[] spr_u2026_;
   private static final TimeZone spr_u203C_ = TimeZone.getTimeZone(sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("V#E"));
   private static final String[] spr_u201D_;
   private static final ThreadLocal<DateFormat> spr_u2031_ = new sprfup();

   public static String spr_u2583__u2536_/* $VF was: spr▃┶ */(Date date) {
      return spr_u2031_.get().format(date);
   }

   static {
      String[] astring = new String[15];
      boolean flag = true;
      astring[0] = sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("dVd?\u0001wE3l^l3XjXj\u0001[i)L~\u001b`R3[i[");
      astring[1] = sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("+T+TB1\nuC\\#\\Ch\u00171&YT|\u0003+\u001dbNk\u0014k");
      astring[2] = sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("dVd3l^l3E3i[\u001b~L)R`\u0001jXjX");
      astring[3] = sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("T+TB1\nuC\\#\\Ch\u0017h\u00171&YT|\u0003+\u001dbNk");
      astring[4] = sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("dVd?\u0001wE>l^l>XjXj\u0001[i>L~\f`R3[");
      astring[5] = sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("T+TB1\nuN\\#\\Nh\u00171&YT|\u0003+\u001dbNk");
      astring[6] = sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("VdV\u0001wE>l^l>XjXj\u0001[i)L~\u001b`R3[");
      astring[7] = sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("+T+1\nuN\\#\\Nh\u0017h\u00171&YT|\u0003+\u001dbNk");
      astring[8] = sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("VdV\u0001wE>l^l>XjXj\u0001[i>L~\f`R3[");
      astring[9] = sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("+T+1\nuC\\#\\Ch\u00171&YT|\u0003+\u001dbNk");
      astring[10] = sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("VdV\u0001wE3l^l3Xj\u0001[i)L~\u001b`R3[");
      astring[11] = sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("+T+=\nuC\\#\\Ch\u00171&YT|\u0003+\u001dbNk");
      astring[12] = sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("VdV\rwE>l^l>XjXj\u0001[i)L~\u001b`R3[");
      astring[13] = sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("+T+=Nu\n<#\\Ch\u0017h\u00171&YT|\u0003+\u001dbNk");
      astring[14] = sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("dVd3l^l3E3XjXj\u0001[i)L~\u001b`R3[");
      spr_u201D_ = astring;
      DateFormat[] adateformat = new DateFormat[spr_u201D_.length];
      flag = true;
      spr_u2026_ = adateformat;
   }

   public static Date spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      if (s.length() == 0) {
         return null;
      }

      ParsePosition parseposition = new ParsePosition(0);
      Date date = spr_u2031_.get().parse(s, parseposition);
      if (parseposition.getIndex() == s.length()) {
         return date;
      }

      synchronized (spr_u201D_) {
         int i = 0;
         int j = spr_u201D_.length;

         for (int k = i; k < j; k = ++i) {
            DateFormat dateformat;
            if ((dateformat = spr_u2026_[i]) == null) {
               (dateformat = new SimpleDateFormat(spr_u201D_[i], Locale.US)).setTimeZone(spr_u203C_);
               spr_u2026_[i] = dateformat;
            }

            parseposition.setIndex(0);
            date = dateformat.parse(s, parseposition);
            if (parseposition.getIndex() != 0) {
               return date;
            }
         }

         return null;
      }
   }

   
       public static /* synthetic */ TimeZone spr_u2584__u2022_() {
           return spr_u203C_;
       }
}
