package com.spire.presentation.packages;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;

public class spruzd extends sprkra implements sprkj {
   public sprvva spr_u2031_;

   public Date spr_u2557__u2031_/* $VF was: spr╗‱ */() {
      try {
         return this.spr_u2031_ instanceof sprgpe ? ((sprgpe)this.spr_u2031_).spr_u25CD__u222B_/* $VF was: spr◍∫ */() : ((sprrpe)this.spr_u2031_).spr_u2557__u2031_/* $VF was: spr╗‱ */();
      } catch (ParseException parseexception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fz\u0000u\u001a}\u00124\u0012u\u0002qVg\u0002f\u001fz\u0011.V"))
               .append(parseexception.getMessage())
               .toString()
         );
      }
   }

   public static spruzd spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof spruzd) {
         return (spruzd)object;
      } else if (object instanceof sprgpe) {
         return new spruzd((sprgpe)object);
      } else if (object instanceof sprrpe) {
         return new spruzd((sprrpe)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprexl.spr_u2156__u201C_/* $VF was: spr⅖“ */("[|E|Ae@2ApDwMf\u000e{@2HsMfA`W(\u000e"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public String spr_u215E__u21A0_/* $VF was: spr⅞↠ */() {
      return this.spr_u2031_ instanceof sprgpe ? ((sprgpe)this.spr_u2031_).spr_u3181__u21C6_/* $VF was: sprㆁ⇆ */() : ((sprrpe)this.spr_u2031_).spr_u215E__u21A0_/* $VF was: spr⅞↠ */();
   }

   public spruzd(Date date) {
      SimpleTimeZone simpletimezone = new SimpleTimeZone(0, sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */(","));
      SimpleDateFormat simpledateformat;
      (simpledateformat = new SimpleDateFormat(sprexl.spr_u2156__u201C_/* $VF was: spr⅖“ */("kWkW_cvJZf\u007fCa]"))).setTimeZone(simpletimezone);
      String s;
      int i;
      if ((
               i = Integer.parseInt(
                  (s = new StringBuilder().insert(0, simpledateformat.format(date)).append(sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */(",")).toString()).substring(0, 4)
               )
            )
            >= 1950
         && i <= 2049) {
         this.spr_u2031_ = new sproue(s.substring(2));
      } else {
         this.spr_u2031_ = new spruqe(s);
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public spruzd(Date date, Locale locale) {
      SimpleTimeZone simpletimezone = new SimpleTimeZone(0, sprexl.spr_u2156__u201C_/* $VF was: spr⅖“ */("t"));
      SimpleDateFormat simpledateformat;
      (simpledateformat = new SimpleDateFormat(sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u000fm\u000fY;p\u0012\\>y\u001bg\u0005"), locale))
         .setTimeZone(simpletimezone);
      String s;
      int i;
      if ((
               i = Integer.parseInt(
                  (s = new StringBuilder().insert(0, simpledateformat.format(date)).append(sprexl.spr_u2156__u201C_/* $VF was: spr⅖“ */("t")).toString()).substring(0, 4)
               )
            )
            >= 1950
         && i <= 2049) {
         this.spr_u2031_ = new sproue(s.substring(2));
      } else {
         this.spr_u2031_ = new spruqe(s);
      }
   }

   @Override
   public String toString() {
      return this.spr_u215E__u21A0_/* $VF was: spr⅞↠ */();
   }

   public spruzd(sprvva sprvva) {
      if (!(sprvva instanceof sprgpe) && !(sprvva instanceof sprrpe)) {
         throw new IllegalArgumentException(
            sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003z\u001dz\u0019c\u00184\u0019v\u001cq\u0015`Vd\u0017g\u0005q\u00124\u0002{V@\u001fy\u0013")
         );
      }

      this.spr_u2031_ = sprvva;
   }

   public static spruzd spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2514__u2022_/* $VF was: spr└• */());
   }
}
