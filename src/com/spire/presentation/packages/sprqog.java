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

public class sprqog {
   public ClassLoader spr_u00B6_;
   public sprtl spr_u201C_;
   public sprslg spr_u2018_;
   public final String spr_u2020_;
   public sprslg spr_u2026_;
   public final String spr_u203C_;
   public String spr_u201D_ = "ISO-8859-1";
   public static final String spr_u2031_ = "ISO-8859-1";

   public Object[] spr_u2538__u2022_/* $VF was: spr┸• */() {
      return this.spr_u2026_.spr_u2538__u2022_/* $VF was: spr┸• */();
   }

   public void spr_u257A__u2022_/* $VF was: spr╺• */(Object object) {
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = object;
      this.spr_u21A1__u2022_/* $VF was: spr↡• */(aobject);
   }

   public sprtl spr_u2523__u2022_/* $VF was: spr┣• */() {
      return this.spr_u201C_;
   }

   public sprqog(String s, String s1, String s2, Object[] aobject) throws NullPointerException, UnsupportedEncodingException {
      this.spr_u2018_ = null;
      this.spr_u201C_ = null;
      this.spr_u00B6_ = null;
      if (s != null && s1 != null && aobject != null) {
         this.spr_u2020_ = s1;
         this.spr_u203C_ = s;
         this.spr_u2026_ = new sprslg(aobject);
         if (!Charset.isSupported(s2)) {
            throw new UnsupportedEncodingException(
               new StringBuilder()
                  .insert(0, sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0006:N:\u0000<\u0001;\u00071\t\u007fL"))
                  .append(s2)
                  .append(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t|B/\u000b2D(\u000b/^,[3Y(N8\u0005"))
                  .toString()
            );
         }

         this.spr_u201D_ = s2;
      } else {
         throw new NullPointerException();
      }
   }

   public void spr_u2584__u2031_/* $VF was: spr▄‱ */(ClassLoader classloader) {
      this.spr_u00B6_ = classloader;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3;
      int l1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int i2 = 4 << 4 ^ 3 << 2 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public void spr_u2510__u2327_/* $VF was: spr┐⌧ */(sprtl sprtl) {
      this.spr_u2026_.spr_u2510__u2327_/* $VF was: spr┐⌧ */(sprtl);
      if (this.spr_u2018_ != null) {
         this.spr_u2018_.spr_u2510__u2327_/* $VF was: spr┐⌧ */(sprtl);
      }

      this.spr_u201C_ = sprtl;
   }

   public sprqog(String s, String s1, Object[] aobject) throws NullPointerException {
      this.spr_u2018_ = null;
      this.spr_u201C_ = null;
      this.spr_u00B6_ = null;
      if (s != null && s1 != null && aobject != null) {
         this.spr_u2020_ = s1;
         this.spr_u203C_ = s;
         this.spr_u2026_ = new sprslg(aobject);
      } else {
         throw new NullPointerException();
      }
   }

   public Object[] spr_u25D0__u2022_/* $VF was: spr◐• */() {
      return this.spr_u2018_ == null ? null : this.spr_u2018_.spr_u2538__u2022_/* $VF was: spr┸• */();
   }

   public String spr_u2159__u2031_/* $VF was: spr⅙‱ */(String s, Locale locale, TimeZone timezone) throws sprhig {
      String s1 = this.spr_u2020_;
      if (s != null) {
         s1 = new StringBuilder().insert(0, s1).append(".").append(s).toString();
      }

      try {
         String s2 = (this.spr_u00B6_ == null ? ResourceBundle.getBundle(this.spr_u203C_, locale) : ResourceBundle.getBundle(this.spr_u203C_, locale, this.spr_u00B6_)).getString(s1);
         if (!this.spr_u201D_.equals("ISO-8859-1")) {
            s2 = new String(s2.getBytes("ISO-8859-1"), this.spr_u201D_);
         }

         if (!this.spr_u2026_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
            s2 = this.spr_u25A1__u2022_/* $VF was: spr□• */(s2, this.spr_u2026_.spr_u2592__u2031_/* $VF was: spr▒‱ */(locale), locale, timezone);
         }

         return this.spr_u2591__u2031_/* $VF was: spr░‱ */(s2, locale);
      } catch (MissingResourceException missingresourceexception) {
         throw new sprhig(
            new StringBuilder()
               .insert(0, sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("->\u0000x\u001a\u007f\b6\u0000;N:\u0000+\u001c&N"))
               .append(s1)
               .append(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("|B2\u000b.N/D)Y?N|M5G9\u000b"))
               .append(this.spr_u203C_)
               .append(".")
               .toString(),
            this.spr_u203C_,
            s1,
            locale,
            this.spr_u00B6_ != null ? this.spr_u00B6_ : this.spr_u2557__u2022_/* $VF was: spr╗• */()
         );
      } catch (UnsupportedEncodingException unsupportedencodingexception) {
         throw new RuntimeException(unsupportedencodingexception);
      }
   }

   public String spr_u2591__u2031_/* $VF was: spr░‱ */(String s, Locale locale) {
      if (this.spr_u2018_ != null) {
         StringBuffer stringbuffer = new StringBuffer(s);
         Object[] aobject = this.spr_u2018_.spr_u2592__u2031_/* $VF was: spr▒‱ */(locale);

         int i;
         for (int j = i = 0; j < aobject.length; j = i) {
            stringbuffer.append(aobject[i++]);
         }

         s = stringbuffer.toString();
      }

      return s;
   }

   public void spr_u21A1__u2022_/* $VF was: spr↡• */(Object[] aobject) {
      if (aobject != null) {
         this.spr_u2018_ = new sprslg(aobject);
         this.spr_u2018_.spr_u2510__u2327_/* $VF was: spr┐⌧ */(this.spr_u201C_);
      } else {
         this.spr_u2018_ = null;
      }
   }

   public ClassLoader spr_u2557__u2022_/* $VF was: spr╗• */() {
      return this.spr_u00B6_;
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

   public sprqog(String s, String s1) throws NullPointerException {
      this.spr_u2018_ = null;
      this.spr_u201C_ = null;
      this.spr_u00B6_ = null;
      if (s != null && s1 != null) {
         this.spr_u2020_ = s1;
         this.spr_u203C_ = s;
         this.spr_u2026_ = new sprslg();
      } else {
         throw new NullPointerException();
      }
   }

   public String spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2020_;
   }

   public String spr_u25A5__u2031_/* $VF was: spr▥‱ */() {
      return this.spr_u203C_;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      stringbuffer.append(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("<:\u001d0\u001b-\r:T\u007fL")).append(this.spr_u203C_);
      stringbuffer.append(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t|b8\u0011|\t")).append(this.spr_u2020_).append(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("L"));
      stringbuffer.append(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("|j.L)F9E(Xf\u000b"))
         .append(this.spr_u2026_.spr_u2538__u2022_/* $VF was: spr┸• */().length)
         .append(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("N1\u0001-\u0003>\u0002"));
      if (this.spr_u2018_ != null && this.spr_u2018_.spr_u2538__u2022_/* $VF was: spr┸• */().length > 0) {
         stringbuffer.append(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u000b"))
            .append(this.spr_u2018_.spr_u2538__u2022_/* $VF was: spr┸• */().length)
            .append(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u000b'\u001a-\u000f"));
      }

      stringbuffer.append(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0019E?D8B2Lf\u000b")).append(this.spr_u201D_);
      stringbuffer.append(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f-3\u000f,\u001d\u0013\u0001>\n:\u001ceN")).append(this.spr_u00B6_);
      return stringbuffer.toString();
   }

   public sprqog(String s, String s1, String s2) throws NullPointerException, UnsupportedEncodingException {
      this.spr_u2018_ = null;
      this.spr_u201C_ = null;
      this.spr_u00B6_ = null;
      if (s != null && s1 != null) {
         this.spr_u2020_ = s1;
         this.spr_u203C_ = s;
         this.spr_u2026_ = new sprslg();
         if (!Charset.isSupported(s2)) {
            throw new UnsupportedEncodingException(
               new StringBuilder()
                  .insert(0, sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bC9\u000b9E?D8B2L|\t"))
                  .append(s2)
                  .append(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u007f\u0007,N1\u0001+N,\u001b/\u001e0\u001c+\u000b;@"))
                  .toString()
            );
         }

         this.spr_u201D_ = s2;
      } else {
         throw new NullPointerException();
      }
   }
}
