package com.spire.presentation.collections;

import com.spire.presentation.DocumentReadException;
import com.spire.presentation.packages.spragp;
import com.spire.presentation.packages.sprawc;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprjsy;
import com.spire.presentation.packages.sprkez;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprkyq;
import com.spire.presentation.packages.sprnyja;
import com.spire.presentation.packages.sprpcz;
import com.spire.presentation.packages.sprqkz;
import com.spire.presentation.packages.sprtbz;
import com.spire.presentation.packages.sprusy;
import com.spire.presentation.packages.sprxez;
import com.spire.presentation.packages.spryfz;
import com.spire.presentation.packages.sprzry;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class TagList {
   public spragp spr_u203C_ = new spragp();
   public spryfz spr_u201D_ = null;
   private static final String spr_u2031_ = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><p:tagLst xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" xmlns:p=\"http://schemas.openxmlformats.org/presentationml/2006/main\"/>";

   public void spr_u215A__u2109_/* $VF was: spr⅚℉ */(sprqkz sprqkz, boolean i) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (i || this.spr_u203C_.size() != 0) {
         if (this.spr_u201D_ == null && (this.spr_u203C_.size() > 0 || i)) {
            this.spr_u201D_ = sprqkz.spr_u2013__u2592_/* $VF was: spr–▒ */(
               "application/vnd.openxmlformats-officedocument.presentationml.tags+xml", sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("gG(^\u0019H*Z\u0012"), "xml"
            );
            this.spr_u201D_.spr_u00B6_ = new sprkez(sprqkz);
            this.spr_u201D_.spr_u00B6_.spr_u00AE_ = this.spr_u201D_;
            this.spr_u201D_.spr_u00B6_.spr_u2328__u253B_/* $VF was: spr⌨┻ */(new sprpcz());
            this.spr_u201D_
               .spr_u00B6_
               .spr_u252A__u253B_/* $VF was: spr┪┻ */(
                  "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><p:tagLst xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" xmlns:p=\"http://schemas.openxmlformats.org/presentationml/2006/main\"/>"
               );
            this.spr_u201D_.spr_u201D_ = this;
         }

         if (this.spr_u201D_ != null) {
            String s = "http://schemas.openxmlformats.org/presentationml/2006/main";
            sprhfr a;
            (a = this.spr_u201D_.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */()).spr_u25A9__u250E_/* $VF was: spr▩┎ */();

            Iterator ax;
            for (Iterator iterator1 = ax = this.spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = ax) {
               sprnyja sprnyja = (sprnyja)ax.next();
               sprhfr axx;
               (axx = a.spr_u25A1__u253B_/* $VF was: spr□┻ */("tag", s)).spr_uFE3C__u253B_/* $VF was: spr︼┻ */("name", (String)sprnyja.getKey());
               axx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("val", (String)sprnyja.getValue());
            }
         }
      }
   }

   public TagList() {
   }

   public String get(String s) {
      if (s == null) {
         throw new NullPointerException("name");
      }

      s = s.toUpperCase();
      return (String)this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
   }

   public String getKey(int i) {
      return (String)this.spr_u203C_.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(i);
   }

   public void remove(String s) {
      if (s == null) {
         throw new NullPointerException("name");
      }

      s = s.toUpperCase();
      this.spr_u203C_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
   }

   public TagList(sprusy sprusy) {
      this.spr_u2156__u2109_/* $VF was: spr⅖℉ */(sprusy);
   }

   public TagList(sprkyq sprkyq) {
      try {
         this.spr_u2154__u2109_/* $VF was: spr⅔℉ */(sprkyq);
      } catch (DocumentReadException documentreadexception) {
         documentreadexception.printStackTrace();
      }
   }

   public void spr_u2530__u2444_/* $VF was: spr┰⑄ */(String s, String s1) {
      if (s == null) {
         throw new NullPointerException("name");
      }

      s = s.toUpperCase();
      this.spr_u203C_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, s1);
   }

   public void spr_u2154__u2109_/* $VF was: spr⅔℉ */(sprkyq sprkyq) throws DocumentReadException {
      sprhfr sprhfr = null;
      sprhfr = sprkyq.spr_u252F__u253B_/* $VF was: spr┯┻ */();
      if (!"tagLst".equals(sprhfr.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
         throw new DocumentReadException(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("DQsLs\u0003sF`GhMf\u0003uBfP/"));
      }

      Iterator iterator = sprhfr.iterator();

      while (iterator.hasNext()) {
         sprhfr sprhfrx;
         if ((sprhfrx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null && "tag".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.append(sprhfrx.spr_u258B__u253B_/* $VF was: spr▋┻ */("name", ""), sprhfrx.spr_u258B__u253B_/* $VF was: spr▋┻ */("val", ""));
         }
      }

      this.spr_u201D_ = sprkyq.spr_u00AE_;
      this.spr_u201D_.spr_u201D_ = this;
   }

   public int indexOfKey(String s) {
      if (s == null) {
         throw new NullPointerException("name");
      }

      s = s.toUpperCase();
      return this.spr_u203C_.spr_u2591__u251F_/* $VF was: spr░┟ */(s);
   }

   public int append(String s, String s1) {
      if (s == null) {
         throw new NullPointerException("name");
      }

      s = s.toUpperCase();
      TagList taglist1;
      if (this.spr_u203C_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(s)) {
         taglist1 = this;
         this.spr_u203C_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, s1);
      } else {
         taglist1 = this;
         this.spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, s1);
      }

      return taglist1.spr_u203C_.spr_u2591__u251F_/* $VF was: spr░┟ */(s);
   }

   public void spr_u2156__u2109_/* $VF was: spr⅖℉ */(sprusy sprusy) {
      int a;
      if (sprusy != null) {
         for (int j = a = 0; j < sprusy.spr_u2031_.size(); j = ++a) {
            if (sprusy.spr_u2031_.get(a) instanceof sprzry) {
               sprzry sprzry = (sprzry)sprusy.spr_u2031_.get(a);
               String s = "";
               String s1 = "";
               if (sprzry.spr_u2031_.size() > 1 && sprzry.spr_u2031_.get(0) instanceof sprxez && sprzry.spr_u2031_.get(1) instanceof sprxez) {
                  s = ((sprxez)sprzry.spr_u2031_.get(0)).spr_u2327_/* $VF was: spr⌧ */();
                  s1 = ((sprxez)sprzry.spr_u2031_.get(1)).spr_u2327_/* $VF was: spr⌧ */();
               }

               if (s.length() > 0) {
                  this.spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s.toUpperCase(), s1);
               }
            }
         }
      }
   }

   public TagList(sprjsy sprjsy) {
      if (sprjsy != null) {
         sprusy sprusy = sprjsy.spr_u250F__u2584_/* $VF was: spr┏▄ */();
         this.spr_u2156__u2109_/* $VF was: spr⅖℉ */(sprusy);
      }
   }

   public int getCount() {
      return this.spr_u203C_.size();
   }

   public String getByInd(int i) {
      return (String)this.spr_u203C_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i);
   }

   public boolean contains(String s) {
      if (s == null) {
         throw new NullPointerException("name");
      }

      s = s.toUpperCase();
      return this.spr_u203C_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(s);
   }

   public void removeAt(int i) {
      this.spr_u203C_.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
   }

   public void clear() {
      this.spr_u203C_.clear();
   }
}
