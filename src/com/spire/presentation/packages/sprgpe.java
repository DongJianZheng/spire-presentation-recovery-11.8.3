package com.spire.presentation.packages;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;

public class sprgpe extends sprvva {
   private byte[] spr_u2031_;

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      return !(sprvva instanceof sprgpe) ? false : sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, ((sprgpe)sprvva).spr_u2031_);
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   public Date spr_u25CD__u222B_/* $VF was: spr◍∫ */() throws ParseException {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u0013D\u0013p'Y\u000eu\"P\u0007N\u0019G"));
      simpledateformat.setTimeZone(new SimpleTimeZone(0, sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018")));
      return simpledateformat.parse(this.spr_u3181__u21C6_/* $VF was: sprㆁ⇆ */());
   }

   @Override
   public String toString() {
      return sprywa.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_);
   }

   public static sprgpe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprgpe) {
         return (sprgpe)object;
      }

      if (object instanceof byte[]) {
         try {
            return (sprgpe)spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0, sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0004^\u0005Y\u0003S\r\u001d\u000fO\u0018R\u0018\u001d\u0003SJZ\u000fI#S\u0019I\u000bS\tXP\u001d")
                  )
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u000e.\u0007%\u0003.B-\u0000(\u0007!\u0016b\u000b,B%\u00076+,\u00116\u0003,\u0001'Xb"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public static sprgpe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprgpe) ? new sprgpe(((sprxue)sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()) : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   public sprgpe(Date date) {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u0013p'Y\u000eu\"P\u0007N\u0019\u001a0\u001a"));
      simpledateformat.setTimeZone(new SimpleTimeZone(0, sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018")));
      this.spr_u2031_ = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(simpledateformat.format(date));
   }

   public String spr_u3181__u21C6_/* $VF was: sprㆁ⇆ */() {
      String s;
      return (s = this.spr_u215E__u21A0_/* $VF was: spr⅞↠ */()).charAt(0) < '5'
         ? new StringBuilder().insert(0, sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\r")).append(s).toString()
         : new StringBuilder().insert(0, sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("S{")).append(s).toString();
   }

   public Date spr_u2557__u2031_/* $VF was: spr╗‱ */() throws ParseException {
      return new SimpleDateFormat(sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u0013p'Y\u000eu\"P\u0007N\u0019G")).parse(this.spr_u215E__u21A0_/* $VF was: spr⅞↠ */());
   }

   public sprgpe(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public sprgpe(String s) {
      this.spr_u2031_ = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(s);

      try {
         this.spr_u2557__u2031_/* $VF was: spr╗‱ */();
      } catch (ParseException parseexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\f4\u0003.\u000b&B&\u00036\u0007b\u00116\u0010+\f%Xb"))
               .append(parseexception.getMessage())
               .toString()
         );
      }
   }

   public String spr_u215E__u21A0_/* $VF was: spr⅞↠ */() {
      String s;
      if ((s = sprywa.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_)).indexOf(45) < 0 && s.indexOf(43) < 0) {
         return s.length() == 11
            ? new StringBuilder().insert(0, s.substring(0, 10)).append(sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rZz'iA\rZ\u0007Z\r")).toString()
            : new StringBuilder().insert(0, s.substring(0, 12)).append(sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005/\u0016IrRxRr")).toString();
      }

      int i;
      if ((i = s.indexOf(45)) < 0) {
         i = s.indexOf(43);
      }

      String s1 = s;
      if (i == s.length() - 3) {
         s1 = new StringBuilder().insert(0, s1).append(sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\r")).toString();
      }

      return i == 10
         ? new StringBuilder()
            .insert(0, s1.substring(0, 10))
            .append(sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("rR\u0005/\u0016"))
            .append(s1.substring(10, 13))
            .append(":")
            .append(s1.substring(13, 15))
            .toString()
         : new StringBuilder()
            .insert(0, s1.substring(0, 12))
            .append(sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */("z'i"))
            .append(s1.substring(12, 15))
            .append(":")
            .append(s1.substring(15, 17))
            .toString();
   }

   public sprgpe(Date date, Locale locale) {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u001b\u000f/&\u0006\n*/\u000f1\u0011e8e"), locale);
      simpledateformat.setTimeZone(new SimpleTimeZone(0, sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */("g")));
      this.spr_u2031_ = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(simpledateformat.format(date));
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(23);
      int i = this.spr_u2031_.length;
      int k = 0;
      sprope.spr_u224B__u222B_/* $VF was: spr≋∫ */(i);

      for (int j = 0; k != i; k = j) {
         sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(this.spr_u2031_[j++]);
      }
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      int i = this.spr_u2031_.length;
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(i) + i;
   }
}
