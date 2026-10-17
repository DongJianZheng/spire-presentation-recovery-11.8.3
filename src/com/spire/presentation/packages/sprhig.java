package com.spire.presentation.packages;

import java.net.URL;
import java.net.URLClassLoader;
import java.util.Locale;

public class sprhig extends RuntimeException {
   public final ClassLoader spr_u2020_;
   public final String spr_u2026_;
   public final Locale spr_u203C_;
   private String spr_u201D_;
   public final String spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3;
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int l1 = (3 ^ 5) << 3 ^ 2;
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

   public Locale spr_u250B__u2022_/* $VF was: spr┋• */() {
      return this.spr_u203C_;
   }

   public String spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u2026_;
   }

   public String spr_u2543__u2022_/* $VF was: spr╃• */() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = sprlya.spr_u2156__u201C_/* $VF was: spr⅖“ */("wgZ&Zi@&RoZb\u0014cZrF\u007f\u0014")
            + this.spr_u2026_
            + sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004FJ\u000fVJW@Q]GJ\u0004IMCA\u000f")
            + this.spr_u2031_
            + sprlya.spr_u2156__u201C_/* $VF was: spr⅖“ */("&RiF&@nQ&XiWgXc\u0014")
            + this.spr_u203C_
            + ".";
         if (this.spr_u2020_ instanceof URLClassLoader) {
            URL[] aurl = ((URLClassLoader)this.spr_u2020_).getURLs();
            this.spr_u201D_ = this.spr_u201D_
               + sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fpGA\u000fB@HCKXMAC\u000fAAP]MJW\u000fMA\u0004[LJ\u0004LHNW\\TNPG\u0004XA]A\u000fWJE]GGAK\u001e\u000f");

            int i;
            for (int j = i = 0; j != aurl.length; j = i) {
               StringBuilder stringbuilder = new StringBuilder().append(this.spr_u201D_).append(aurl[i]);
               i++;
               this.spr_u201D_ = stringbuilder.append(" ").toString();
            }
         }
      }

      return this.spr_u201D_;
   }

   public ClassLoader spr_u2557__u2022_/* $VF was: spr╗• */() {
      return this.spr_u2020_;
   }

   public sprhig(String s, Throwable throwable, String s1, String s2, Locale locale, ClassLoader classloader) {
      super(s, throwable);
      this.spr_u2031_ = s1;
      this.spr_u2026_ = s2;
      this.spr_u203C_ = locale;
      this.spr_u2020_ = classloader;
   }

   public sprhig(String s, String s1, String s2, Locale locale, ClassLoader classloader) {
      super(s);
      this.spr_u2031_ = s1;
      this.spr_u2026_ = s2;
      this.spr_u203C_ = locale;
      this.spr_u2020_ = classloader;
   }

   public String spr_u25A5__u2031_/* $VF was: spr▥‱ */() {
      return this.spr_u2031_;
   }
}
