package com.spire.presentation.packages;

import java.net.URL;
import java.net.URLClassLoader;
import java.util.Locale;

public class sprqbd extends RuntimeException {
   public final String spr_u2020_;
   public final Locale spr_u2026_;
   private String spr_u203C_;
   public final String spr_u201D_;
   public final ClassLoader spr_u2031_;

   public ClassLoader spr_u2557__u2022_/* $VF was: spr╗• */() {
      return this.spr_u2031_;
   }

   public String spr_u25A5__u2031_/* $VF was: spr▥‱ */() {
      return this.spr_u2020_;
   }

   public Locale spr_u250B__u2022_/* $VF was: spr┋• */() {
      return this.spr_u2026_;
   }

   public String spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u201D_;
   }

   public sprqbd(String s, String s1, String s2, Locale locale, ClassLoader classloader) {
      super(s);
      this.spr_u2020_ = s1;
      this.spr_u201D_ = s2;
      this.spr_u2026_ = locale;
      this.spr_u2031_ = classloader;
   }

   public String spr_u2543__u2022_/* $VF was: spr╃• */() {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014o9.9a#.1g9jwk9z%ww")
            + this.spr_u201D_
            + spruqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u0018dQx\u0014y\u001e\u007f\u0003i\u0014*\u0017c\u001doQ")
            + this.spr_u2020_
            + sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */(".1a%.#f2.;a4o;kw")
            + this.spr_u2026_
            + ".";
         if (this.spr_u2031_ instanceof URLClassLoader) {
            URL[] aurl = ((URLClassLoader)this.spr_u2031_).getURLs();
            this.spr_u203C_ = this.spr_u203C_
               + spruqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "Q^\u0019oQl\u001ef\u001de\u0006c\u001fmQo\u001f~\u0003c\u0014yQc\u001f*\u0005b\u0014*\u0012f\u0010y\u0002z\u0010~\u0019*\u0006o\u0003oQy\u0014k\u0003i\u0019o\u00150Q"
               );

            int i;
            for (int j = i = 0; j != aurl.length; j = i) {
               StringBuilder stringbuilder = new StringBuilder().append(this.spr_u203C_).append(aurl[i]);
               i++;
               this.spr_u203C_ = stringbuilder.append(" ").toString();
            }
         }
      }

      return this.spr_u203C_;
   }

   public sprqbd(String s, Throwable throwable, String s1, String s2, Locale locale, ClassLoader classloader) {
      super(s, throwable);
      this.spr_u2020_ = s1;
      this.spr_u201D_ = s2;
      this.spr_u2026_ = locale;
      this.spr_u2031_ = classloader;
   }
}
