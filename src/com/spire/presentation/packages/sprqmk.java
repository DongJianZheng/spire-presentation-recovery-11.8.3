package com.spire.presentation.packages;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.text.DateFormat;
import java.text.Format;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.TimeZone;

public class sprqmk {
   public sprfjk spr_u00B6_;
   public sprnu spr_u201C_;
   public static final String spr_u2018_ = "ISO-8859-1";
   public ClassLoader spr_u2020_;
   public String spr_u2026_ = "ISO-8859-1";
   public final String spr_u203C_;
   public final String spr_u201D_;
   public sprfjk spr_u2031_ = null;

   public sprqmk(String s, String s1, Object[] aobject) throws NullPointerException {
      this.spr_u201C_ = null;
      this.spr_u2020_ = null;
      if (s != null && s1 != null && aobject != null) {
         this.spr_u201D_ = s1;
         this.spr_u203C_ = s;
         this.spr_u00B6_ = new sprfjk(aobject);
      } else {
         throw new NullPointerException();
      }
   }

   public ClassLoader spr_u2557__u2022_/* $VF was: spr╗• */() {
      return this.spr_u2020_;
   }

   public void spr_u203C__u2444_/* $VF was: spr‼⑄ */(sprnu sprnu) {
      this.spr_u00B6_.spr_u203C__u2444_/* $VF was: spr‼⑄ */(sprnu);
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u203C__u2444_/* $VF was: spr‼⑄ */(sprnu);
      }

      this.spr_u201C_ = sprnu;
   }

   public Object[] spr_u25D0__u2022_/* $VF was: spr◐• */() {
      return this.spr_u2031_ == null ? null : this.spr_u2031_.spr_u2538__u2022_/* $VF was: spr┸• */();
   }

   public String spr_u25A5__u2031_/* $VF was: spr▥‱ */() {
      return this.spr_u203C_;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      stringbuffer.append(sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("{VZ\\\\AJV\u0013\u0013\u000b")).append(this.spr_u203C_);
      stringbuffer.append(sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("M9&}U9M")).append(this.spr_u201D_).append(sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b"));
      stringbuffer.append(sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("9.k\bl\u0002|\u0001m\u001c#O"))
         .append(this.spr_u00B6_.spr_u2538__u2022_/* $VF was: spr┸• */().length)
         .append(sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t]FADRE"));
      if (this.spr_u2031_ != null && this.spr_u2031_.spr_u2538__u2022_/* $VF was: spr┸• */().length > 0) {
         stringbuffer.append(sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("5O"))
            .append(this.spr_u2031_.spr_u2538__u2022_/* $VF was: spr┸• */().length)
            .append(sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013LK]AH"));
      }

      stringbuffer.append(sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\\\u0001z\u0000}\u0006w\b#O")).append(this.spr_u2026_);
      stringbuffer.append(sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013j_H@Z\u007fFRMV[\t\t")).append(this.spr_u2020_);
      return stringbuffer.toString();
   }

   public Object[] spr_u2538__u2022_/* $VF was: spr┸• */() {
      return this.spr_u00B6_.spr_u2538__u2022_/* $VF was: spr┸• */();
   }

   public sprqmk(String s, String s1, String s2) throws NullPointerException, UnsupportedEncodingException {
      this.spr_u201C_ = null;
      this.spr_u2020_ = null;
      if (s != null && s1 != null) {
         this.spr_u201D_ = s1;
         this.spr_u203C_ = s;
         this.spr_u00B6_ = new sprfjk();
         if (!Charset.isSupported(s2)) {
            throw new UnsupportedEncodingException(
               new StringBuilder()
                  .insert(0, sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0007|O|\u0001z\u0000}\u0006w\b9M"))
                  .append(s2)
                  .append(sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0013@@\t]FG\t@\\CY\\[GLW\u0007"))
                  .toString()
            );
         }

         this.spr_u2026_ = s2;
      } else {
         throw new NullPointerException();
      }
   }

   public String spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u201D_;
   }

   public void spr_u21A1__u2022_/* $VF was: spr↡• */(Object[] aobject) {
      if (aobject != null) {
         this.spr_u2031_ = new sprfjk(aobject);
         this.spr_u2031_.spr_u203C__u2444_/* $VF was: spr‼⑄ */(this.spr_u201C_);
      } else {
         this.spr_u2031_ = null;
      }
   }

   public String spr_u25A1__u2022_/* $VF was: spr□• */(String s, Object[] aobject, Locale locale, TimeZone timezone) {
      MessageFormat messageformat = new MessageFormat(" ");
      messageformat.setLocale(locale);
      messageformat.applyPattern(s);
      if (!timezone.equals(TimeZone.getDefault())) {
         Format[] aformat = messageformat.getFormats();

         int i;
         for (int j = i = 0; j < aformat.length; j = ++i) {
            if (aformat[i] instanceof DateFormat) {
               DateFormat dateformat = (DateFormat)aformat[i];
               dateformat.setTimeZone(timezone);
               messageformat.setFormat(i, dateformat);
            }
         }
      }

      return messageformat.format(aobject);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int k1 = (3 ^ 5) << 3 ^ 2;
      int l1 = (3 ^ 5) << 3 ^ 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprqmk(String s, String s1) throws NullPointerException {
      this.spr_u201C_ = null;
      this.spr_u2020_ = null;
      if (s != null && s1 != null) {
         this.spr_u201D_ = s1;
         this.spr_u203C_ = s;
         this.spr_u00B6_ = new sprfjk();
      } else {
         throw new NullPointerException();
      }
   }

   public void spr_u2584__u2031_/* $VF was: spr▄‱ */(ClassLoader classloader) {
      this.spr_u2020_ = classloader;
   }

   public String spr_u2159__u2031_/* $VF was: spr⅙‱ */(String s, Locale locale, TimeZone timezone) throws sprljk {
      String s1 = this.spr_u201D_;
      if (s != null) {
         s1 = new StringBuilder().insert(0, s1).append(".").append(s).toString();
      }

      try {
         String s2 = (this.spr_u2020_ == null ? ResourceBundle.getBundle(this.spr_u203C_, locale) : ResourceBundle.getBundle(this.spr_u203C_, locale, this.spr_u2020_)).getString(s1);
         if (!this.spr_u2026_.equals("ISO-8859-1")) {
            s2 = new String(s2.getBytes("ISO-8859-1"), this.spr_u2026_);
         }

         if (!this.spr_u00B6_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
            s2 = this.spr_u25A1__u2022_/* $VF was: spr□• */(s2, this.spr_u00B6_.spr_u2592__u2031_/* $VF was: spr▒‱ */(locale), locale, timezone);
         }

         return this.spr_u2591__u2031_/* $VF was: spr░‱ */(s2, locale);
      } catch (MissingResourceException missingresourceexception) {
         throw new sprljk(
            new StringBuilder()
               .insert(0, sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */(",x\u0001>\u001b9\tp\u0001}O|\u0001m\u001d`O"))
               .append(s1)
               .append(sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013@]\tAL@FF[PL\u0013OZEV\t"))
               .append(this.spr_u203C_)
               .append(".")
               .toString(),
            this.spr_u203C_,
            s1,
            locale,
            this.spr_u2020_ != null ? this.spr_u2020_ : this.spr_u2557__u2022_/* $VF was: spr╗• */()
         );
      } catch (UnsupportedEncodingException unsupportedencodingexception) {
         throw new RuntimeException(unsupportedencodingexception);
      }
   }

   public sprnu spr_u2523__u2022_/* $VF was: spr┣• */() {
      return this.spr_u201C_;
   }

   public sprqmk(String s, String s1, String s2, Object[] aobject) throws NullPointerException, UnsupportedEncodingException {
      this.spr_u201C_ = null;
      this.spr_u2020_ = null;
      if (s != null && s1 != null && aobject != null) {
         this.spr_u201D_ = s1;
         this.spr_u203C_ = s;
         this.spr_u00B6_ = new sprfjk(aobject);
         if (!Charset.isSupported(s2)) {
            throw new UnsupportedEncodingException(
               new StringBuilder()
                  .insert(0, sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0007|O|\u0001z\u0000}\u0006w\b9M"))
                  .append(s2)
                  .append(sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0013@@\t]FG\t@\\CY\\[GLW\u0007"))
                  .toString()
            );
         }

         this.spr_u2026_ = s2;
      } else {
         throw new NullPointerException();
      }
   }

   public void spr_u257A__u2022_/* $VF was: spr╺• */(Object object) {
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = object;
      this.spr_u21A1__u2022_/* $VF was: spr↡• */(aobject);
   }

   public String spr_u2591__u2031_/* $VF was: spr░‱ */(String s, Locale locale) {
      if (this.spr_u2031_ != null) {
         StringBuffer stringbuffer = new StringBuffer(s);
         Object[] aobject = this.spr_u2031_.spr_u2592__u2031_/* $VF was: spr▒‱ */(locale);

         int i;
         for (int j = i = 0; j < aobject.length; j = i) {
            stringbuffer.append(aobject[i++]);
         }

         s = stringbuffer.toString();
      }

      return s;
   }
}
