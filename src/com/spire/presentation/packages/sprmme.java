package com.spire.presentation.packages;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;

public class sprmme extends sprkra implements sprkj {
   public sprvva spr_u2031_;

   public Date spr_u2557__u2031_/* $VF was: spr╗‱ */() {
      try {
         return this.spr_u2031_ instanceof sprgpe ? ((sprgpe)this.spr_u2031_).spr_u25CD__u222B_/* $VF was: spr◍∫ */() : ((sprrpe)this.spr_u2031_).spr_u2557__u2031_/* $VF was: spr╗‱ */();
      } catch (ParseException parseexception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fA\u0000N\u001aF\u0012\u000f\u0012N\u0002JV\\\u0002]\u001fA\u0011\u0015V"))
               .append(parseexception.getMessage())
               .toString()
         );
      }
   }

   public sprmme(Date date, Locale locale) {
      SimpleTimeZone simpletimezone = new SimpleTimeZone(0, sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f"));
      SimpleDateFormat simpledateformat;
      (simpledateformat = new SimpleDateFormat(spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u000fV\u000fb;K\u0012g>B\u001b\\\u0005"), locale))
         .setTimeZone(simpletimezone);
      String s;
      int i;
      if ((
               i = Integer.parseInt(
                  (s = new StringBuilder().insert(0, simpledateformat.format(date)).append(sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f")).toString())
                     .substring(0, 4)
               )
            )
            >= 1950
         && i <= 2049) {
         this.spr_u2031_ = new sproue(s.substring(2));
      } else {
         this.spr_u2031_ = new spruqe(s);
      }
   }

   public String spr_u215E__u21A0_/* $VF was: spr⅞↠ */() {
      return this.spr_u2031_ instanceof sprgpe ? ((sprgpe)this.spr_u2031_).spr_u3181__u21C6_/* $VF was: sprㆁ⇆ */() : ((sprrpe)this.spr_u2031_).spr_u215E__u21A0_/* $VF was: spr⅞↠ */();
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public sprmme(Date date) {
      SimpleTimeZone simpletimezone = new SimpleTimeZone(0, spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */(","));
      SimpleDateFormat simpledateformat;
      (simpledateformat = new SimpleDateFormat(sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b<\u000b<?\b\u0016!:\r\u001f(\u00016"))).setTimeZone(simpletimezone);
      String s;
      int i;
      if ((
               i = Integer.parseInt(
                  (s = new StringBuilder().insert(0, simpledateformat.format(date)).append(spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */(",")).toString()).substring(0, 4)
               )
            )
            >= 1950
         && i <= 2049) {
         this.spr_u2031_ = new sproue(s.substring(2));
      } else {
         this.spr_u2031_ = new spruqe(s);
      }
   }

   public static sprmme spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprmme) {
         return (sprmme)object;
      } else if (object instanceof sprgpe) {
         return new sprmme((sprgpe)object);
      } else if (object instanceof sprrpe) {
         return new sprmme((sprrpe)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001c.\u001c*\u0005+R*\u0010/\u0017&\u0006e\u001b+R#\u0013&\u0006*\u0000<He"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public static sprmme spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2514__u2022_/* $VF was: spr└• */());
   }

   /** @deprecated */
   public sprmme(sprvva sprvva) {
      if (!(sprvva instanceof sprgpe) && !(sprvva instanceof sprrpe)) {
         throw new IllegalArgumentException(
            spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003A\u001dA\u0019X\u0018\u000f\u0019M\u001cJ\u0015[V_\u0017\\\u0005J\u0012\u000f\u0002@V{\u001fB\u0013")
         );
      }

      this.spr_u2031_ = sprvva;
   }
}
