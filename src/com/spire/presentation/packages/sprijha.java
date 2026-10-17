package com.spire.presentation.packages;

import java.util.Iterator;

public class sprijha extends sprtoha {
   private boolean spr_u2018_;
   private String spr_u2020_;
   private boolean spr_u2026_;
   private boolean spr_u203C_;
   private sprwvn spr_u201D_ = new sprwvn();
   private String spr_u2031_;

   public String spr_u2476__u21AE__uFEFF__u2014_/* $VF was: spr⑶↮﻿— */() {
      if (this.spr_u2449__u203C__uFEFF__u2014_/* $VF was: spr⑉‼﻿— */()) {
         return sprraia.spr_u201D_;
      }

      if (this.spr_u2326__uFE3C__uFEFF__u2014_/* $VF was: spr⌦︼﻿— */() == null && this.spr_u2544__uFE3B__uFEFF__u2014_/* $VF was: spr╄︻﻿— */() == null && this.spr_u2586__u21A0__uFEFF__u2014_/* $VF was: spr▆↠﻿— */() == null) {
         return sprraia.spr_u201D_;
      }

      if (this.spr_u2031_ == null) {
         sprijha sprijha;
         if (this.spr_u224B__u2476_/* $VF was: spr≋⑶ */() != null) {
            this.spr_u2031_ = "";
            sprijha = this;
         } else {
            label47: {
               if (this.spr_u2544__uFE3B__uFEFF__u2014_/* $VF was: spr╄︻﻿— */() != null && !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2544__uFE3B__uFEFF__u2014_/* $VF was: spr╄︻﻿— */(), sprraia.spr_u201D_)) {
                  this.spr_u2031_ = this.spr_uFE3B__u21AE__uFEFF__u2014_/* $VF was: spr︻↮﻿— */();
               } else {
                  this.spr_u2031_ = this.spr_uFE3B__u21AE__uFEFF__u2014_/* $VF was: spr︻↮﻿— */();
                  if (this.spr_u2031_ == null) {
                     sprijha = this;
                     this.spr_u2031_ = sprraia.spr_u201D_;
                     break label47;
                  }
               }

               sprijha = this;
            }
         }

         sprijha.spr_u2042__u21AE__uFEFF__u2014_/* $VF was: spr⁂↮﻿— */(new sprwvn());
      }

      return this.spr_u2031_;
   }

   public void spr_u2042__u21AE__uFEFF__u2014_/* $VF was: spr⁂↮﻿— */(sprwvn sprwvn) {
      String s = this.spr_u2476__u21AE__uFEFF__u2014_/* $VF was: spr⑶↮﻿— */();
      if (this.spr_u2544__uFE3B__uFEFF__u2014_/* $VF was: spr╄︻﻿— */() != null) {
         this.spr_u203C_ = true;
      }

      if (this.spr_u2026_) {
         throw this.spr_uFEFF__u2014__u2022__uFEFF__u2014_/* $VF was: spr﻿—•﻿— */(sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("NQ\u007fV\u007fF+Mn\\~MxVdQ+HjL+YdJe[%"));
      }

      this.spr_u2026_ = true;
      if (this.spr_u2018_) {
         for (Object __recoveredObject62 : sprwvn) { String s3 = (String)__recoveredObject62;
            if (this.spr_u201D_.contains(s3)) {
               String s4 = sprbgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("w8J)\\9\u00198W)P)@}N<J}_2L3]}[8M*\\8W}BmD}X3]}BlD");
               Object[] aobject = new Object[2];
               boolean flag = true;
               aobject[0] = s3;
               aobject[1] = this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
               throw this.spr_uFEFF__u2014__u2022__uFEFF__u2014_/* $VF was: spr﻿—•﻿— */(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s4, aobject));
            }
         }

         this.spr_u2026_ = false;
      } else {
         int i = s.length();
         int j = 0;

         int k;
         for (int l = k = 0; l < i; l = ++k) {
            switch (s.charAt(k)) {
               case '&':

                  j = k + 1;
                  break;
               case ';':
                  if (j != 0) {
                     String s1;
                     if ((s1 = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, j, k - j)).length() == 0) {
                        throw this.spr_uFEFF__u2014__u2022__uFEFF__u2014_/* $VF was: spr﻿—•﻿— */(sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("NQ\u007fV\u007fF+MnYnMnQhZ+QjRn\u001fbL+RbLxVeX%"));
                     }

                     if (s1.charAt(0) != '#' && sprazga.spr_u2446__u06E9__uFEFF__u2014_/* $VF was: spr⑆۩﻿— */(s1) < 0) {
                        this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(s1);
                        sprijha sprijha = this.spr_u2531__u2042_/* $VF was: spr┱⁂ */().spr_u2585__u21AE__uFEFF__u2014_/* $VF was: spr▅↮﻿— */().spr_u2243__u253B_/* $VF was: spr≃┻ */(s1);
                        if (sprijha != null) {
                           if (sprijha.spr_u2544__uFE3B__uFEFF__u2014_/* $VF was: spr╄︻﻿— */() != null) {
                              this.spr_u203C_ = true;
                           }

                           sprwvn.spr_u3028__u00AC_/* $VF was: spr〨¬ */(this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                           sprijha.spr_u2042__u21AE__uFEFF__u2014_/* $VF was: spr⁂↮﻿— */(sprwvn);
                           Iterator iterator = sprijha.spr_u201D_.iterator();
                           Iterator iterator1 = iterator;

                           while (iterator1.hasNext()) {
                              String s2 = (String)iterator.next();
                              iterator1 = iterator;
                              this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(s2);
                           }

                           sprwvn.spr_u2527__u00AC_/* $VF was: spr┧¬ */(this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                           s = sprraia.spr_u2522__u222B__uFEFF__u2014_/* $VF was: spr┢∫﻿— */(
                              sprraia.spr_u00A7__u222B__uFEFF__u2014_/* $VF was: spr§∫﻿— */(s, j - 1, s1.length() + 2), j - 1, sprijha.spr_u2476__u21AE__uFEFF__u2014_/* $VF was: spr⑶↮﻿— */()
                           );
                           k -= s1.length() + 1;
                           i = s.length();
                        }

                        j = 0;
                     }
                  }
            }
         }

         if (j != 0) {
            this.spr_u2531__u2042_/* $VF was: spr┱⁂ */()
               .spr_u252B__u21AE__uFEFF__u2014_/* $VF was: spr┫↮﻿— */(
                  new sprrqga(
                     sprbgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("p3O<U4]}K8_8K8W>\\}Z5X/X>M8K}\u001e{\u001e}P.\u0019.I8Z4_4\\9\u0017"),
                     this.spr_u2579__u2018_/* $VF was: spr╹‘ */(),
                     this.spr_u253D__u2019_/* $VF was: spr┽’ */(),
                     null,
                     this.spr_u222E__u253B_/* $VF was: spr∮┻ */(),
                     null
                  )
               );
         }

         this.spr_u2018_ = true;
         this.spr_u2026_ = false;
      }
   }

   public void spr_u25A4__u21AE__uFEFF__u2014_/* $VF was: spr▤↮﻿— */(String s) {
      this.spr_u2020_ = s;
   }

   public boolean spr_u2588__u21AE__uFEFF__u2014_/* $VF was: spr█↮﻿— */() {
      if (!this.spr_u2018_) {
         this.spr_u2042__u21AE__uFEFF__u2014_/* $VF was: spr⁂↮﻿— */(new sprwvn());
      }

      return this.spr_u203C_;
   }

   public sprijha(sprvoha sprvoha) {
      super(sprvoha);
   }

   public String spr_u224B__u2476_/* $VF was: spr≋⑶ */() {
      return this.spr_u2020_;
   }
}
