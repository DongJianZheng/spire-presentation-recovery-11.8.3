package com.spire.presentation.packages;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;

public class sprrcm extends sprqqe implements sprlm {
   public sprxgf spr_u2031_;

   public static sprrcm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      if (!i) {
         throw new IllegalArgumentException(sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("O5C4O8\f4X8A}A(_)\f?I}I%\\1E>E)@$\f)M:K8H"));
      } else {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u2525__u2502_/* $VF was: spr┥│ */());
      }
   }

   public sprrcm(Date date, Locale locale) {
      SimpleTimeZone simpletimezone = new SimpleTimeZone(0, sprasg.spr_u2156__u201C_/* $VF was: spr⅖“ */("z"));
      SimpleDateFormat simpledateformat;
      (simpledateformat = new SimpleDateFormat(sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("$U$U\u0010a9H\u0015d0A._"), locale)).setTimeZone(simpletimezone);
      String s;
      int i;
      if ((
               i = Integer.parseInt(
                  (s = new StringBuilder().insert(0, simpledateformat.format(date)).append(sprasg.spr_u2156__u201C_/* $VF was: spr⅖“ */("z")).toString()).substring(0, 4)
               )
            )
            >= 1950
         && i <= 2049) {
         this.spr_u2031_ = new sprdwm(s.substring(2));
      } else {
         this.spr_u2031_ = new sprkxm(s);
      }
   }

   @Override
   public String toString() {
      return this.spr_u215E__u21A0_/* $VF was: spr⅞↠ */();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public sprrcm(Date date) {
      SimpleTimeZone simpletimezone = new SimpleTimeZone(0, sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("v"));
      SimpleDateFormat simpledateformat;
      (simpledateformat = new SimpleDateFormat(sprasg.spr_u2156__u201C_/* $VF was: spr⅖“ */("CYCYwm^DrhWMIS"), sprwgn.spr_u2031_)).setTimeZone(simpletimezone);
      String s;
      int i;
      if ((
               i = Integer.parseInt(
                  (s = new StringBuilder().insert(0, simpledateformat.format(date)).append(sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("v")).toString()).substring(0, 4)
               )
            )
            >= 1950
         && i <= 2049) {
         this.spr_u2031_ = new sprdwm(s.substring(2));
      } else {
         this.spr_u2031_ = new sprkxm(s);
      }
   }

   public Date spr_u2557__u2031_/* $VF was: spr╗‱ */() {
      try {
         return this.spr_u2031_ instanceof sprgen ? ((sprgen)this.spr_u2031_).spr_u25CD__u222B_/* $VF was: spr◍∫ */() : ((sprjfn)this.spr_u2031_).spr_u2557__u2031_/* $VF was: spr╗‱ */();
      } catch (ParseException parseexception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprasg.spr_u2156__u201C_/* $VF was: spr⅖“ */("ITV[LSD\u001aD[T_\u0000ITHITG\u0000\u0000"))
               .append(parseexception.getMessage())
               .toString()
         );
      }
   }

   public static sprrcm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprrcm) {
         return (sprrcm)object;
      } else if (object instanceof sprgen) {
         return new sprrcm((sprgen)object);
      } else if (object instanceof sprjfn) {
         return new sprrcm((sprjfn)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y3G3C*B}C?F8O)\f4B}J<O)C/Ug\f")).append(object.getClass().getName()).toString()
         );
      }
   }

   public String spr_u215E__u21A0_/* $VF was: spr⅞↠ */() {
      return this.spr_u2031_ instanceof sprgen ? ((sprgen)this.spr_u2031_).spr_u3181__u21C6_/* $VF was: sprㆁ⇆ */() : ((sprjfn)this.spr_u2031_).spr_u215E__u21A0_/* $VF was: spr⅞↠ */();
   }

   public sprrcm(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprgen) && !(sprxgf instanceof sprjfn)) {
         throw new IllegalArgumentException(sprasg.spr_u2156__u201C_/* $VF was: spr⅖“ */("UTKTOMN\u001aOXJ_CN\u0000JAIS_D\u001aTU\u0000nIWE"));
      }

      this.spr_u2031_ = sprxgf;
   }
}
