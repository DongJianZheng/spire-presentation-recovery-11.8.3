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

public class sprktc {
   public static final String spr_u00B6_ = "ISO-8859-1";
   public ClassLoader spr_u201C_;
   public sprqc spr_u2018_;
   public String spr_u2020_ = "ISO-8859-1";
   public final String spr_u2026_;
   public sprmcd spr_u203C_ = null;
   public final String spr_u201D_;
   public sprmcd spr_u2031_;

   public sprktc(String s, String s1, String s2) throws NullPointerException, UnsupportedEncodingException {
      this.spr_u2018_ = null;
      this.spr_u201C_ = null;
      if (s != null && s1 != null) {
         this.spr_u2026_ = s1;
         this.spr_u201D_ = s;
         this.spr_u2031_ = new sprmcd(this);
         if (!Charset.isSupported(s2)) {
            throw new UnsupportedEncodingException(
               new StringBuilder()
                  .insert(0, sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u001aURU\u001cS\u001dT\u001b^\u0015\u0010P"))
                  .append(s2)
                  .append(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("05{f2{}a2fgebz`awq<"))
                  .toString()
            );
         }

         this.spr_u2020_ = s2;
      } else {
         throw new NullPointerException();
      }
   }

   public void spr_u21A1__u2022_/* $VF was: spr↡• */(Object[] aobject) {
      if (aobject != null) {
         this.spr_u203C_ = new sprmcd(this, aobject);
         this.spr_u203C_.spr_u25A8__u2031_/* $VF was: spr▨‱ */(this.spr_u2018_);
      } else {
         this.spr_u203C_ = null;
      }
   }

   public sprqc spr_u2523__u2022_/* $VF was: spr┣• */() {
      return this.spr_u2018_;
   }

   public String spr_u2591__u2031_/* $VF was: spr░‱ */(String s, Locale locale) {
      if (this.spr_u203C_ != null) {
         StringBuffer stringbuffer = new StringBuffer(s);
         Object[] aobject = this.spr_u203C_.spr_u2592__u2031_/* $VF was: spr▒‱ */(locale);

         int i;
         for (int j = i = 0; j < aobject.length; j = i) {
            stringbuffer.append(aobject[i++]);
         }

         s = stringbuffer.toString();
      }

      return s;
   }

   public void spr_u2584__u2031_/* $VF was: spr▄‱ */(ClassLoader classloader) {
      this.spr_u201C_ = classloader;
   }

   public ClassLoader spr_u2557__u2022_/* $VF was: spr╗• */() {
      return this.spr_u201C_;
   }

   public Object[] spr_u2538__u2022_/* $VF was: spr┸• */() {
      return this.spr_u2031_.spr_u2538__u2022_/* $VF was: spr┸• */();
   }

   public sprktc(String s, String s1) throws NullPointerException {
      this.spr_u2018_ = null;
      this.spr_u201C_ = null;
      if (s != null && s1 != null) {
         this.spr_u2026_ = s1;
         this.spr_u201D_ = s;
         this.spr_u2031_ = new sprmcd(this);
      } else {
         throw new NullPointerException();
      }
   }

   public String spr_u25A5__u2031_/* $VF was: spr▥‱ */() {
      return this.spr_u201D_;
   }

   public void spr_u257A__u2022_/* $VF was: spr╺• */(Object object) {
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = object;
      this.spr_u21A1__u2022_/* $VF was: spr↡• */(aobject);
   }

   public sprktc(String s, String s1, String s2, Object[] aobject) throws NullPointerException, UnsupportedEncodingException {
      this.spr_u2018_ = null;
      this.spr_u201C_ = null;
      if (s != null && s1 != null && aobject != null) {
         this.spr_u2026_ = s1;
         this.spr_u201D_ = s;
         this.spr_u2031_ = new sprmcd(this, aobject);
         if (!Charset.isSupported(s2)) {
            throw new UnsupportedEncodingException(
               new StringBuilder()
                  .insert(0, sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u001aURU\u001cS\u001dT\u001b^\u0015\u0010P"))
                  .append(s2)
                  .append(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("05{f2{}a2fgebz`awq<"))
                  .toString()
            );
         }

         this.spr_u2020_ = s2;
      } else {
         throw new NullPointerException();
      }
   }

   public sprktc(String s, String s1, Object[] aobject) throws NullPointerException {
      this.spr_u2018_ = null;
      this.spr_u201C_ = null;
      if (s != null && s1 != null && aobject != null) {
         this.spr_u2026_ = s1;
         this.spr_u201D_ = s;
         this.spr_u2031_ = new sprmcd(this, aobject);
      } else {
         throw new NullPointerException();
      }
   }

   public String spr_u2159__u2031_/* $VF was: spr⅙‱ */(String s, Locale locale, TimeZone timezone) throws sprqbd {
      String s1 = this.spr_u2026_;
      if (s != null) {
         s1 = new StringBuilder().insert(0, s1).append(".").append(s).toString();
      }

      try {
         String s2 = (this.spr_u201C_ == null ? ResourceBundle.getBundle(this.spr_u201D_, locale) : ResourceBundle.getBundle(this.spr_u201D_, locale, this.spr_u201C_)).getString(s1);
         if (!this.spr_u2020_.equals("ISO-8859-1")) {
            s2 = new String(s2.getBytes("ISO-8859-1"), this.spr_u2020_);
         }

         if (!this.spr_u2031_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
            s2 = this.spr_u25A1__u2022_/* $VF was: spr□• */(s2, this.spr_u2031_.spr_u2592__u2031_/* $VF was: spr▒‱ */(locale), locale, timezone);
         }

         return this.spr_u2591__u2031_/* $VF was: spr░‱ */(s2, locale);
      } catch (MissingResourceException missingresourceexception) {
         throw new sprqbd(
            new StringBuilder()
               .insert(0, sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */("1Q\u001c\u0017\u0006\u0010\u0014Y\u001cTRU\u001cD\u0000IR"))
               .append(s1)
               .append(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("5{{2gwf}``vw5t|~p2"))
               .append(this.spr_u201D_)
               .append(".")
               .toString(),
            this.spr_u201D_,
            s1,
            locale,
            this.spr_u201C_ != null ? this.spr_u201C_ : this.spr_u2557__u2022_/* $VF was: spr╗• */()
         );
      } catch (UnsupportedEncodingException unsupportedencodingexception) {
         throw new RuntimeException(unsupportedencodingexception);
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

   public String spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2026_;
   }

   public Object[] spr_u25D0__u2022_/* $VF was: spr◐• */() {
      return this.spr_u203C_ == null ? null : this.spr_u203C_.spr_u2538__u2022_/* $VF was: spr┸• */();
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      stringbuffer.append(sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */(" U\u0001_\u0007B\u0011UH\u0010P")).append(this.spr_u201D_);
      stringbuffer.append(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("05[q(50")).append(this.spr_u2026_).append(sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */("P"));
      stringbuffer.append(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("5Sgu`\u007fp|aa/2"))
         .append(this.spr_u2031_.spr_u2538__u2022_/* $VF was: spr┸• */().length)
         .append(sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */("R^\u001dB\u001fQ\u001e"));
      if (this.spr_u203C_ != null && this.spr_u203C_.spr_u2538__u2022_/* $VF was: spr┸• */().length > 0) {
         stringbuffer.append(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("92"))
            .append(this.spr_u203C_.spr_u2538__u2022_/* $VF was: spr┸• */().length)
            .append(sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u0017H\u0006B\u0013"));
      }

      stringbuffer.append(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("2P|v}q{{u/2")).append(this.spr_u2020_);
      stringbuffer.append(sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00101\\\u0013C\u0001|\u001dQ\u0016U\u0000\nR")).append(this.spr_u201C_);
      return stringbuffer.toString();
   }

   public void spr_u25A8__u2031_/* $VF was: spr▨‱ */(sprqc sprqc) {
      this.spr_u2031_.spr_u25A8__u2031_/* $VF was: spr▨‱ */(sprqc);
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u25A8__u2031_/* $VF was: spr▨‱ */(sprqc);
      }

      this.spr_u2018_ = sprqc;
   }
}
