package com.spire.presentation.packages;


import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.sprfva;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprgur;
import com.spire.presentation.packages.sprlnga;
import com.spire.presentation.packages.sprned;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.spruiha;
import com.spire.presentation.packages.sprzzga;
public class sprncha extends sprlnga {
   private sprzzga spr_u00AE_;
   private boolean spr_u00A9_;
   private boolean spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private boolean spr_u2018_;
   private boolean spr_u2020_;
   private sprzzga spr_u2026_;
   private boolean spr_u203C_;
   private sprghha spr_u201D_;
   private sprghha spr_u2031_ = new sprghha();

   @Override
   public char spr_u224B__u2031__uFEFF__u2014_/* $VF was: spr≋‱﻿— */() {
      return '"';
   }

   @Override
   public String spr_u25A0__u250E_/* $VF was: spr■┎ */() {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() != 1) {
         return sprraia.spr_u201D_;
      } else if (this.spr_u2018_) {
         return sprraia.spr_u201D_;
      } else {
         return this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 3 ? "http://www.w3.org/2000/xmlns/" : this.spr_u00AE_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
      }
   }

   @Override
   public int spr_u2516__u253B_/* $VF was: spr┖┻ */() {
      return 0;
   }

   @Override
   public boolean spr_u250D__u2018_/* $VF was: spr┍‘ */() {
      sprfva sprfva = this.spr_u00AE_ instanceof sprfva ? (sprfva)this.spr_u00AE_ : null;
      return sprfva != null && sprfva.spr_u250D__u2018_/* $VF was: spr┍‘ */();
   }

   @Override
   public String spr_u222E__u253B_/* $VF was: spr∮┻ */() {
      return this.spr_u00AE_.spr_u222E__u253B_/* $VF was: spr∮┻ */();
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u2019_ = true;
      this.spr_u203C_ = true;
   }

   @Override
   public spruiha spr_u3027__u252E_/* $VF was: spr〧┮ */() {
      return this.spr_u00AE_.spr_u3027__u252E_/* $VF was: spr〧┮ */();
   }

   @Override
   public String spr_u2243__u253B_/* $VF was: spr≃┻ */(String s) {
      String s1 = null;
      String s2 = null;
      String[] astring2 = new String[1];
      boolean flag = true;
      astring2[0] = s1;
      String[] astring = astring2;
      astring2 = new String[1];
      flag = true;
      astring2[0] = s2;
      String[] astring1 = astring2;
      this.spr_u2547__u21A1__uFEFF__u2014_/* $VF was: spr╇↡﻿— */(s, astring, astring1);
      s1 = astring[0];
      s2 = astring1[0];
      return this.spr_u3020__u253B_/* $VF was: spr〠┻ */(s1, s2);
   }

   @Override
   public boolean spr_u00A7_/* $VF was: spr§ */() {
      if (this.spr_u203C_) {
         return false;
      }

      if (this.spr_u2513__u3020_/* $VF was: spr┓〠 */() != null) {
         this.spr_u2513__u3020_/* $VF was: spr┓〠 */().spr_u2504_/* $VF was: spr┄ */();
      }

      switch (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */()) {
         case 0:

            this.spr_u2020_ = true;
            this.spr_u2026_ = this.spr_u00AE_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
            if (this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 0 && !this.spr_u00AE_.spr_u322E__u20DE__u06E9__uFEFF__u2014_/* $VF was: spr㈮⃞۩﻿— */()) {
               this.spr_u00A9_ = false;
               this.spr_u203C_ = true;
               return false;
            }

            this.spr_u201C_ = this.spr_u2500__u21A0__uFEFF__u2014_/* $VF was: spr─↠﻿— */();
            return true;
         case 1:
            if ((this.spr_u2589__u2542_/* $VF was: spr▉╂ */() || this.spr_u00A9_) && this.spr_u2026_.spr_u2523__u06E9__uFEFF__u2014_/* $VF was: spr┣۩﻿— */(this.spr_u00AE_)) {
               this.spr_u203C_ = true;
               return false;
            }
         default:
            sprncha sprncha;
            label96: {
               this.spr_u2042__u2542_/* $VF was: spr⁂╂ */();
               if (!this.spr_u00A9_ && this.spr_u00AE_.spr_u322E__u20DE__u06E9__uFEFF__u2014_/* $VF was: spr㈮⃞۩﻿— */()) {
                  this.spr_u00B6_++;
               } else {
                  if (!this.spr_u00A9_ && !this.spr_u00AE_.spr_u2589__u2542_/* $VF was: spr▉╂ */() && this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
                     sprncha = this;
                     this.spr_u00A9_ = true;
                     break label96;
                  }

                  if (this.spr_u00AE_.spr_u252F__uFE3B__uFEFF__u2014_/* $VF was: spr┯︻﻿— */()) {
                     sprncha = this;
                     this.spr_u00A9_ = false;
                     break label96;
                  }

                  this.spr_u00AE_.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */();
                  if (this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 0) {
                     this.spr_u00A9_ = false;
                     this.spr_u203C_ = true;
                     return false;
                  }

                  this.spr_u00A9_ = this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1;
                  if (this.spr_u00A9_) {
                     sprncha = this;
                     this.spr_u00B6_--;
                     break label96;
                  }
               }

               sprncha = this;
            }

            if (!sprncha.spr_u00A9_ && this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
               this.spr_u201C_ = this.spr_u2500__u21A0__uFEFF__u2014_/* $VF was: spr─↠﻿— */();
            } else {
               this.spr_u201C_ = 0;
            }

            return true;
         case 2:
         case 3:
         case 4:
            return false;
      }
   }

   @Override
   public boolean spr_u21A1__u2030__uFEFF__u2014_/* $VF was: spr↡‰﻿— */() {
      if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() != 2) {
         return false;
      }

      if (this.spr_u2018_) {
         return false;
      }

      this.spr_u2018_ = true;
      return true;
   }

   @Override
   public String spr_u25A7__u253B_/* $VF was: spr▧┻ */() {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() != 1) {
         return sprraia.spr_u201D_;
      } else if (this.spr_u2018_) {
         return sprraia.spr_u201D_;
      } else {
         return this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 3 && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u00AE_.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), sprraia.spr_u201D_)
            ? "xmlns"
            : this.spr_u00AE_.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      }
   }

   public sprncha(sprzzga sprzzga) {
      this.spr_u201D_ = new sprghha();
      this.spr_u00B6_ = 0;
      this.spr_u201C_ = 0;
      this.spr_u00AE_ = sprzzga.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public String spr_u2525__u2018_/* $VF was: spr┥‘ */(String s) {
      sprzzga sprzzga = this.spr_u00AE_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();

      String s1;
      label55: {
         try {
            this.spr_u2042__u2542_/* $VF was: spr⁂╂ */();
            if (this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
               this.spr_u00AE_.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */();
            }

            if (this.spr_u00AE_.spr_u322E__u20DE__uFE3B__uFEFF__u2014_/* $VF was: spr㈮⃞︻﻿— */()) {
               do {
                  if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u00AE_.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)) {
                     s1 = this.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */();
                     break label55;
                  }
               } while (this.spr_u00AE_.spr_u2535__u06E9__uFEFF__u2014_/* $VF was: spr┵۩﻿— */());
            }

            s1 = null;
         } catch (Throwable throwable) {
            this.spr_u00AE_ = sprzzga;
            throw throwable;
         }

         this.spr_u00AE_ = sprzzga;
         return s1;
      }

      this.spr_u00AE_ = sprzzga;
      return s1;
   }

   @Override
   public String spr_u2540_/* $VF was: spr╀ */() {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() != 1) {
         return sprraia.spr_u201D_;
      }

      switch (this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
         case 0:
         case 1:

            return sprraia.spr_u201D_;
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
            return this.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */();
         default:
            throw new spreica(
               sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("no_hHtY:uJLnETLlD}LnBh\riY{Yo^:Di\ra\u001dg\rmEsNr\rs^:CuY:LyN\u007f]nLxA\u007f\rnB:uwAHH{I\u007f_4")
            );
      }
   }

   @Override
   public boolean spr_u2120__u2502_/* $VF was: spr℠│ */() {
      switch (this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:

            return true;
         default:
            return false;
      }
   }

   @Override
   public int spr_u2586__u2122_/* $VF was: spr▆™ */() {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() != 1) {
         return 0;
      }

      if (this.spr_u00A9_) {
         return 15;
      }

      if (this.spr_u2018_) {
         return 3;
      }

      switch (this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
         case 0:

            return 0;
         case 1:
            return 1;
         case 2:
         case 3:
            return 2;
         case 4:
            return 3;
         case 5:
            return 14;
         case 6:
            return 13;
         case 7:
            return 7;
         case 8:
            return 8;
         default:
            String s = sprned.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002n3i$u5;\u0019K o)U m(| o.iah5z5n2;(ha`qfal)r\"sar2;/t5; x\"~1o y-~ao.;\u0019v-I$z%~35");
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */();
            throw new spreica(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   @Override
   public sprfva spr_u2020__u253B_/* $VF was: spr†┻ */() {
      return this.spr_u00AE_.spr_u2020__u253B_/* $VF was: spr†┻ */();
   }

   @Override
   public String spr_u258D__u250F_/* $VF was: spr▍┏ */() {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() != 1) {
         return sprraia.spr_u201D_;
      } else if (this.spr_u2018_) {
         return sprraia.spr_u201D_;
      } else {
         return this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 3 && !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u00AE_.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), sprraia.spr_u201D_)
            ? "xmlns"
            : this.spr_u00AE_.spr_u258D__u250F_/* $VF was: spr▍┏ */();
      }
   }

   @Override
   public boolean spr_u2589__u2542_/* $VF was: spr▉╂ */() {
      return this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() != 1 ? false : this.spr_u00AE_.spr_u2589__u2542_/* $VF was: spr▉╂ */();
   }

   @Override
   public String spr_u3020__u253B_/* $VF was: spr〠┻ */(String s, String s1) {
      String s2;
      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s2 = this.spr_u00AE_.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1), sprraia.spr_u201D_)) {
         return s2;
      } else {
         return this.spr_u00AE_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */().spr_u2157__u2030__uFEFF__u2014_/* $VF was: spr⅗‰﻿— */(s, s1) ? sprraia.spr_u201D_ : null;
      }
   }

   @Override
   public boolean spr_u232C__u2030__uFEFF__u2014_/* $VF was: spr⌬‰﻿— */() {
      return true;
   }

   @Override
   public String spr_u251F__u2446_/* $VF was: spr┟⑆ */() {
      this.spr_u2031_.spr_u215B__u2505_/* $VF was: spr⅛┅ */(0);
      label53:
      switch (this.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
         case 1:

            if (this.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
               return sprraia.spr_u201D_;
            }

            sprncha sprnchax = this;

            while (true) {
               sprnchax.spr_u00A7_/* $VF was: spr§ */();
               switch (this.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
                  case 3:
                  case 4:
                  case 13:
                  case 14:
                     sprnchax = this;


                     this.spr_u2031_.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2540_/* $VF was: spr╀ */());
                     break;
                  default:
                     break label53;
               }
            }
         case 2:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         default:
            return sprraia.spr_u201D_;
         case 3:
         case 4:
         case 13:
         case 14:
            sprncha sprncha = this;

            label36:
            while (true) {
               switch (sprncha.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
                  case 3:
                  case 4:
                  case 13:
                  case 14:
                     sprncha = this;


                     this.spr_u2031_.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2540_/* $VF was: spr╀ */());
                     this.spr_u00A7_/* $VF was: spr§ */();
                     break;
                  default:
                     break label36;
               }
            }
      }

      String s = this.spr_u2031_.toString();
      this.spr_u2031_.spr_u215B__u2505_/* $VF was: spr⅛┅ */(0);
      return s;
   }

   @Override
   public String spr_u258B__u253B_/* $VF was: spr▋┻ */(String s, String s1) {
      return this.spr_u3020__u253B_/* $VF was: spr〠┻ */(s, s1);
   }

   @Override
   public int spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */() {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() != 1) {
         return 0;
      } else if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 2) {
         return this.spr_u00B6_ + 1;
      } else {
         return this.spr_u2018_ ? this.spr_u00B6_ + 2 : this.spr_u00B6_;
      }
   }

   @Override
   public int spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() {
      if (this.spr_u203C_) {
         return 3;
      } else if (this.spr_u2019_) {
         return 4;
      } else {
         return !this.spr_u2020_ ? 0 : 1;
      }
   }

   @Override
   public int spr_u2539__u2030__uFEFF__u2014_/* $VF was: spr┹‰﻿— */() {
      return this.spr_u201C_;
   }

   @Override
   public boolean spr_u252D__u2542_/* $VF was: spr┭╂ */() {
      switch (this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
         case 1:

            return this.spr_u257B__u203B__uFEFF__u2014_/* $VF was: spr╻※﻿— */();
         case 2:
            return this.spr_u2506__u21A1__uFEFF__u2014_/* $VF was: spr┆↡﻿— */(this.spr_u00AE_.spr_u252D__u2542_/* $VF was: spr┭╂ */());
         case 3:
            if (this.spr_u2506__u21A1__uFEFF__u2014_/* $VF was: spr┆↡﻿— */(this.spr_u00AE_.spr_u2018__u06E9__uFEFF__u2014_/* $VF was: spr‘۩﻿— */(2))) {
               return true;
            } else {
               sprzzga sprzzga = this.spr_u00AE_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
               this.spr_u00AE_.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */();
               if (this.spr_u2506__u21A1__uFEFF__u2014_/* $VF was: spr┆↡﻿— */(this.spr_u00AE_.spr_u257B__u203B__uFEFF__u2014_/* $VF was: spr╻※﻿— */())) {
                  return true;
               }

               this.spr_u00AE_.spr_u2530__u06E9__uFEFF__u2014_/* $VF was: spr┰۩﻿— */(sprzzga);
               return false;
            }
         default:
            return false;
      }
   }

   @Override
   public boolean spr_u2042__u2542_/* $VF was: spr⁂╂ */() {
      if (this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() != 2 && this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() != 3) {
         return false;
      }

      this.spr_u2018_ = false;
      return this.spr_u00AE_.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */();
   }

   @Override
   public String spr_u2553__u203B__uFEFF__u2014_/* $VF was: spr╓※﻿— */(int i) {
      return this.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   @Override
   public String spr_u2525__u253B_/* $VF was: spr┥┻ */() {
      return this.spr_u00AE_.spr_u2525__u253B_/* $VF was: spr┥┻ */();
   }

   @Override
   public String spr_u251B__u253B_/* $VF was: spr┛┻ */(String s) {
      String s1 = null;
      String s2 = null;
      String[] astring2 = new String[1];
      boolean flag = true;
      astring2[0] = s1;
      String[] astring = astring2;
      astring2 = new String[1];
      flag = true;
      astring2[0] = s2;
      String[] astring1 = astring2;
      this.spr_u2547__u21A1__uFEFF__u2014_/* $VF was: spr╇↡﻿— */(s, astring, astring1);
      s1 = astring[0];
      s2 = astring1[0];
      return this.spr_u3020__u253B_/* $VF was: spr〠┻ */(s1, s2);
   }

   @Override
   public boolean spr_u2540__u2030__uFEFF__u2014_/* $VF was: spr╀‰﻿— */() {
      return true;
   }

   @Override
   public boolean spr_u215E__u203C__uFEFF__u2014_/* $VF was: spr⅞‼﻿— */(String s) {
      String s1 = null;
      String s2 = null;
      String[] astring2 = new String[1];
      boolean flag = true;
      astring2[0] = s1;
      String[] astring = astring2;
      astring2 = new String[1];
      flag = true;
      astring2[0] = s2;
      String[] astring1 = astring2;
      this.spr_u2547__u21A1__uFEFF__u2014_/* $VF was: spr╇↡﻿— */(s, astring, astring1);
      s1 = astring[0];
      s2 = astring1[0];
      return this.spr_u2157__u2030__uFEFF__u2014_/* $VF was: spr⅗‰﻿— */(s1, s2);
   }

   @Override
   public void spr_u25A2__u203C__uFEFF__u2014_/* $VF was: spr▢‼﻿— */() {
      throw new spreica();
   }

   @Override
   public boolean spr_u257B__u203B__uFEFF__u2014_/* $VF was: spr╻※﻿— */() {
      switch (this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
         case 1:
         case 2:
         case 3:

            if (this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 3 || this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 2) {
               this.spr_u00AE_.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */();
            }

            return this.spr_u2506__u21A1__uFEFF__u2014_/* $VF was: spr┆↡﻿— */(this.spr_u00AE_.spr_u215D__u06E9__uFEFF__u2014_/* $VF was: spr⅝۩﻿— */(2))
               ? true
               : this.spr_u2506__u21A1__uFEFF__u2014_/* $VF was: spr┆↡﻿— */(this.spr_u00AE_.spr_u257B__u203B__uFEFF__u2014_/* $VF was: spr╻※﻿— */());
         default:
            return false;
      }
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() != 1) {
         return sprraia.spr_u201D_;
      }

      if (this.spr_u2018_) {
         return sprraia.spr_u201D_;
      }

      if (this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 3) {
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u00AE_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprraia.spr_u201D_)) {
            return "xmlns";
         }

         String[] astring = new String[2];
         boolean flag = true;
         astring[0] = sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("UwAt^ ");
         astring[1] = this.spr_u00AE_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
         return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
      } else {
         return this.spr_u00AE_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
      }
   }

   @Override
   public boolean spr_u244A__u2508_/* $VF was: spr⑊┈ */() {
      return this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() == 3;
   }

   @Override
   public boolean spr_u2157__u2030__uFEFF__u2014_/* $VF was: spr⅗‰﻿— */(String s, String s1) {
      boolean flag = "http://www.w3.org/2000/xmlns/".equals(s1);
      sprzzga sprzzga = null;
      switch (this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
         case 1:
         case 2:
         case 3:

            if (this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 3 || this.spr_u00AE_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 2) {
               sprzzga = this.spr_u00AE_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
               this.spr_u2042__u2542_/* $VF was: spr⁂╂ */();
            }

            if (this.spr_u257B__u203B__uFEFF__u2014_/* $VF was: spr╻※﻿— */()) {
               do {
                  boolean flag1 = false;
                  boolean flag2;
                  if (flag) {
                     flag2 = "xmlns".equals(s)
                        ? sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u00AE_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprraia.spr_u201D_)
                        : sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, this.spr_u00AE_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  } else {
                     flag1 = sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u00AE_.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)
                        && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u00AE_.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1);
                     flag2 = flag1;
                  }

                  if (flag2) {
                     this.spr_u2018_ = false;
                     return true;
                  }
               } while (this.spr_u252D__u2542_/* $VF was: spr┭╂ */());

               this.spr_u2042__u2542_/* $VF was: spr⁂╂ */();
            }
         default:
            if (sprzzga != null) {
               this.spr_u00AE_ = sprzzga;
            }

            return false;
      }
   }

   private boolean spr_u2506__u21A1__uFEFF__u2014_(boolean arg0) {
      if (arg0) {
         this.spr_u2018_ = false;
      }

      return (boolean)arg0;
   }

   private void spr_u2547__u21A1__uFEFF__u2014_(String arg0, String[] arg1, String[] arg2) {
      if ("xmlns".equals(arg0)) {
         arg1[0] = "xmlns";
         arg2[0] = "http://www.w3.org/2000/xmlns/";
      } else {
         arg1[0] = arg0;
         arg2[0] = sprraia.spr_u201D_;
         int var4;
         if ((var4 = sprraia.spr_u2522__u21C6__uFEFF__u2014_(arg0, ':')) > 0) {
            arg1[0] = sprraia.spr_u2247__u222B__uFEFF__u2014_(arg0, var4 + 1, arg0.length() - var4 - 1);
            arg2[0] = this.spr_u2525__u2018_(sprraia.spr_u2247__u222B__uFEFF__u2014_(arg0, 0, var4));
            if ("xmlns".equals(sprraia.spr_u2247__u222B__uFEFF__u2014_(arg0, 0, var4))) {
               arg2[0] = "http://www.w3.org/2000/xmlns/";
            }
         }

      }
   }

   private /* synthetic */ int spr_u2500__u21A0__uFEFF__u2014_() {
        if (this.spr_u2505__u203C__uFEFF__u2014_() != 1) {
            return 0;
        }
        int n = 0;
        if (this.spr_u00AE_.spr_u257B__u203B__uFEFF__u2014_()) {
            do {
                ++n;
            } while (this.spr_u00AE_.spr_u252D__u2542_());
            this.spr_u00AE_.spr_u322B__u20E1__u06E9__uFEFF__u2014_();
        }
        if (this.spr_u00AE_.spr_u215D__u06E9__uFEFF__u2014_(2)) {
            do {
                ++n;
            } while (this.spr_u00AE_.spr_u2018__u06E9__uFEFF__u2014_(2));
            this.spr_u00AE_.spr_u322B__u20E1__u06E9__uFEFF__u2014_();
        }
        return n;
    }
}
