package com.spire.presentation.packages;

import java.net.URL;
import java.net.URLClassLoader;
import java.util.Locale;

public class sprljk extends RuntimeException {
   public final ClassLoader spr_u2020_;
   public final String spr_u2026_;
   public final String spr_u203C_;
   public final Locale spr_u201D_;
   private String spr_u2031_;

   public String spr_u25A5__u2031_/* $VF was: spr▥‱ */() {
      return this.spr_u2026_;
   }

   public Locale spr_u250B__u2022_/* $VF was: spr┋• */() {
      return this.spr_u201D_;
   }

   public sprljk(String s, Throwable throwable, String s1, String s2, Locale locale, ClassLoader classloader) {
      super(s, throwable);
      this.spr_u2026_ = s1;
      this.spr_u203C_ = s2;
      this.spr_u201D_ = locale;
      this.spr_u2020_ = classloader;
   }

   public String spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u203C_;
   }

   public ClassLoader spr_u2557__u2022_/* $VF was: spr╗• */() {
      return this.spr_u2020_;
   }

   public sprljk(String s, String s1, String s2, Locale locale, ClassLoader classloader) {
      super(s);
      this.spr_u2026_ = s1;
      this.spr_u203C_ = s2;
      this.spr_u201D_ = locale;
      this.spr_u2020_ = classloader;
   }

   public String spr_u2543__u2022_/* $VF was: spr╃• */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("n3CrC=YrK;C6\r7C&_+\r")
            + this.spr_u203C_
            + sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u000bvBj\u0007k\rm\u0010{\u00078\u0004q\u000e}B")
            + this.spr_u2026_
            + sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("rK=_rY:HrA=N3A7\r")
            + this.spr_u201D_
            + ".";
         if (this.spr_u2020_ instanceof URLClassLoader) {
            URL[] aurl = ((URLClassLoader)this.spr_u2020_).getURLs();
            this.spr_u2031_ = this.spr_u2031_
               + sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "BL\n}B~\rt\u000ew\u0015q\f\u007fB}\fl\u0010q\u0007kBq\f8\u0016p\u00078\u0001t\u0003k\u0011h\u0003l\n8\u0015}\u0010}Bk\u0007y\u0010{\n}\u0006\"B"
               );

            int i;
            for (int j = i = 0; j != aurl.length; j = i) {
               StringBuilder stringbuilder = new StringBuilder().append(this.spr_u2031_).append(aurl[i]);
               i++;
               this.spr_u2031_ = stringbuilder.append(" ").toString();
            }
         }
      }

      return this.spr_u2031_;
   }
}
