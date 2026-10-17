package com.spire.presentation.packages;


import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprgvja;
import com.spire.presentation.packages.sprhlaa;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprpxo;
import com.spire.presentation.packages.sprtea;
@sprtea
public class sprmop {
   private String[] spr_u2020_;
   private static final int spr_u2026_ = 4;
   private static String spr_u203C_;
   private int spr_u201D_;
   private static String[] spr_u2031_;

   public void spr_u25A1__u2521_/* $VF was: spr□┡ */(int i, String[] astring) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(astring, "array");
      this.spr_u2247__u2529_/* $VF was: spr≇┩ */(i, astring, astring.length);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u201D_--;
      if (i < this.spr_u201D_) {
         System.arraycopy(this.spr_u2020_, i + 1, this.spr_u2020_, i, this.spr_u201D_ - i);
      }

      this.spr_u2020_[this.spr_u201D_] = spr_u203C_;
   }

   public sprmop(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("5'&'5/\"?"));
      String[] astring = new String[i];
      boolean flag = true;
      this.spr_u2020_ = astring;
   }

   public void spr_u222C__u2529_/* $VF was: spr∬┩ */(sprgvja[] asprgvja) {
      this.spr_u2581__u2521_/* $VF was: spr▁┡ */(asprgvja, 0);
   }

   public int spr_u232E__u2521_/* $VF was: spr⌮┡ */(String s, int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      return sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u2020_, s, i, j);
   }

   public static sprmop spr_u2022__u2521_/* $VF was: spr•┡ */() {
      return new sprmop(16);
   }

   static {
      String[] astring = new String[0];
      boolean flag = true;
      spr_u2031_ = astring;
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();

      int i;
      for (int j = i = 0; j < this.spr_u201D_; j = i) {
         if (i != 0) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, " ");
         }

         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, this.spr_u2020_[i++]);
      }

      return stringbuilder.toString();
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2020_, 0, this.spr_u201D_);
      this.spr_u201D_ = 0;
   }

   public void spr_u224B__u2529_/* $VF was: spr≋┩ */(int i, sprgvja[] asprgvja, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, k);
      System.arraycopy(this.spr_u2020_, i, asprgvja, j, k);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_;
   }

   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprjgga.spr_u222F__u203B__uFEFF__u2014_/* $VF was: spr∯※﻿— */(this.spr_u2020_, i, j);
   }

   public sprmop(String[] astring, boolean i) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(astring, "array");
      this.spr_u201D_ = astring.length;
      if (i) {
         String[] astring1 = new String[this.spr_u201D_];
         boolean flag = true;
         this.spr_u2020_ = astring1;
         System.arraycopy(astring, 0, this.spr_u2020_, 0, astring.length);
      } else {
         this.spr_u2020_ = astring;
      }
   }

   public sprmop() {
      this.spr_u2020_ = spr_u2031_;
   }

   public boolean spr_u2440__u2516_/* $VF was: spr⑀┖ */(String s) {
      return this.spr_u201D_ == 0 ? false : this.spr_u2586__u2521_/* $VF was: spr▆┡ */(s) >= 0;
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u2020_.length * 0.9);
      if (this.spr_u201D_ < i) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u201D_);
      }
   }

   public void spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(String s) {
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u201D_ + 1);
      this.spr_u2020_[this.spr_u201D_++] = s;
   }

   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      if (j != 0) {
         this.spr_u201D_ -= j;
         if (i < this.spr_u201D_) {
            System.arraycopy(this.spr_u2020_, i + j, this.spr_u2020_, i, this.spr_u201D_ - i);
         }

         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2020_, this.spr_u201D_, j);
      }
   }

   public String spr_u2534_/* $VF was: spr┴ */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u2020_[i];
   }

   public sprmop spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprmop sprmop = new sprmop(j);
      System.arraycopy(this.spr_u2020_, i, sprmop.spr_u2020_, 0, j);
      sprmop.spr_u201D_ = j;
      return sprmop;
   }

   public void spr_u2581__u2521_/* $VF was: spr▁┡ */(sprgvja[] asprgvja, int i) {
      System.arraycopy(this.spr_u2020_, 0, asprgvja, i, this.spr_u201D_);
   }

   public int spr_u3027__u2521_/* $VF was: spr〧┡ */(String s, int i) {
      return this.spr_u232E__u2521_/* $VF was: spr⌮┡ */(s, i, this.spr_u201D_ - i);
   }
   private void spr_u2031__u2510_(int minimumCapacity) {
      if (this.spr_u2020_.length >= minimumCapacity) {
         return;
      }
      int newCapacity = this.spr_u2020_.length == 0 ? 4 : this.spr_u2020_.length * 2;
      if (newCapacity < minimumCapacity) {
         newCapacity = minimumCapacity;
      }
      this.spr_u233E__u2507_(newCapacity);
   }


   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i != this.spr_u2020_.length) {
         sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, "value");
         if (i < this.spr_u201D_) {
            throw new IllegalArgumentException(
               sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002.3f%63%? ?#2f5'&'5/\"?v/%f:#%5v2>'8f\".3f53$43(\"f%/,#xK\\\u0016747+3234v(7+3|v07*##")
            );
         }

         if (i > 0) {
            String[] astring1 = new String[i];
            boolean flag = true;
            String[] astring = astring1;
            if (this.spr_u201D_ > 0) {
               System.arraycopy(this.spr_u2020_, 0, astring, 0, this.spr_u201D_);
            }

            this.spr_u2020_ = astring;
         } else {
            this.spr_u2020_ = spr_u2031_;
         }
      }
   }

   public int spr_u224C__u2521_/* $VF was: spr≌┡ */(String s, int i) {
      return this.spr_u2516__u2521_/* $VF was: spr┖┡ */(s, i, i + 1);
   }

   public void spr_u203B__u2529_/* $VF was: spr※┩ */(sprmop sprmop) {
      this.spr_u2555__u2521_/* $VF was: spr╕┡ */(this.spr_u201D_, sprmop);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2020_.length;
   }

   public sprmop(sprmop sprmop) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprmop, "list");
      this.spr_u2020_ = sprmop.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      this.spr_u201D_ = sprmop.spr_u201D_;
   }

   public void spr_u232D__u222D_/* $VF was: spr⌭∭ */(int i, String s) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2020_[i] = s;
   }

   public void spr_u25A5__u2521_/* $VF was: spr▥┡ */(String[] astring) {
      this.spr_u25A1__u2521_/* $VF was: spr□┡ */(this.spr_u201D_, astring);
   }

   public int spr_u2507__u2521_/* $VF was: spr┇┡ */(String s) {
      return this.spr_u224C__u2521_/* $VF was: spr≌┡ */(s, this.spr_u201D_ - 1);
   }

   public void spr_u2555__u2521_/* $VF was: spr╕┡ */(int i, sprmop sprmop) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprmop, "list");
      this.spr_u2247__u2529_/* $VF was: spr≇┩ */(i, sprmop.spr_u2020_, sprmop.spr_u201D_);
   }

   public String[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      String[] astring1 = new String[this.spr_u201D_];
      boolean flag = true;
      String[] astring = astring1;
      System.arraycopy(this.spr_u2020_, 0, astring, 0, this.spr_u201D_);
      return astring;
   }

   public int spr_u2586__u2521_/* $VF was: spr▆┡ */(String s) {
      return this.spr_u3027__u2521_/* $VF was: spr〧┡ */(s, 0);
   }

   public sprmop(String[] astring) {
      this(astring, true);
   }

   public void spr_u251F__u2521_/* $VF was: spr┟┡ */(int i, String s) {
      this.spr_u25A0__u2521_/* $VF was: spr■┡ */(i);
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u201D_ + 1);
      if (i < this.spr_u201D_) {
         System.arraycopy(this.spr_u2020_, i, this.spr_u2020_, i + 1, this.spr_u201D_ - i);
      }

      this.spr_u2020_[i] = s;
      this.spr_u201D_++;
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u201D_);
   }

   public boolean spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      int i;
      if ((i = this.spr_u2586__u2521_/* $VF was: spr▆┡ */(s)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
         return true;
      } else {
         return false;
      }
   }

   public int spr_u2516__u2521_/* $VF was: spr┖┡ */(String s, int i, int j) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(this.spr_u201D_ - 1 - i, j);
      return sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u2020_, s, i, j);
   }

   
       private /* synthetic */ void spr_u00B6__u2529_(int arg0, int arg1) {
           sprpop.spr_u25A9__u2523_((int)arg0, (String)"index");
           sprpop.spr_u25A9__u2523_((int)arg1, (String)"count");
           if (arg0 + arg1 > this.spr_u201D_) {
               throw new IllegalArgumentException(sprpxo.spr_u2156__u201C_((String)"0p\u00018\u0003q\u0012}\n8\rv\u0000}\u001c8\u000bjKy\n|D{\u000bm\nlDk\u0014}\u0007q\u0002aDy\n8\rv\u0012y\bq\u00008\u000b~\u0002k\u0001lDt\u0001v\u0003l\f6"));
           }
       }
   private void spr_u2515__u2521_(int index) { sprpop.spr_u232B__u252B_(index, 0, this.spr_u201D_ - 1, "index"); }



   private /* synthetic */ void spr_u25A0__u2521_(int arg0) {
           sprpop.spr_u232B__u252B_((int)arg0, (int)0, (int)this.spr_u201D_, (String)"index");
       }

   private void spr_u2247__u2529_(int arg0, java.lang.String[] arg1, int arg2) {
      this.spr_u25A0__u2521_((int)(arg0));
      if (arg2 != 0) {
         int recoveredValue0 = this.spr_u201D_;
         int recoveredValue1 = (recoveredValue0 + arg2);
         this.spr_u2031__u2510_((int)(recoveredValue1));
         int recoveredValue2 = this.spr_u201D_;
         if (arg0 >= recoveredValue2) {
            java.lang.String[] recoveredValue3 = this.spr_u2020_;
            if (((java.lang.Object)(recoveredValue3)) != ((java.lang.Object)(arg1))) {
               java.lang.String[] recoveredValue4 = this.spr_u2020_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue4), (int)(arg0), (int)(arg2));
               int recoveredValue5 = this.spr_u201D_;
               int recoveredValue6 = (recoveredValue5 + arg2);
               this.spr_u201D_ = recoveredValue6;
               return;
            } else {
               java.lang.String[] recoveredValue7 = this.spr_u2020_;
               java.lang.String[] recoveredValue8 = this.spr_u2020_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue8), (int)(arg0), (int)(arg0));
               java.lang.String[] recoveredValue9 = this.spr_u2020_;
               int recoveredValue10 = (arg0 + arg2);
               java.lang.String[] recoveredValue11 = this.spr_u2020_;
               int recoveredValue12 = (arg0 * 2);
               int recoveredValue13 = this.spr_u201D_;
               int recoveredValue14 = (recoveredValue13 - arg0);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(recoveredValue10), (java.lang.Object)(recoveredValue11), (int)(recoveredValue12), (int)(recoveredValue14));
               int recoveredValue15 = this.spr_u201D_;
               int recoveredValue16 = (recoveredValue15 + arg2);
               this.spr_u201D_ = recoveredValue16;
               return;
            }
         } else {
            java.lang.String[] recoveredValue17 = this.spr_u2020_;
            java.lang.String[] recoveredValue18 = this.spr_u2020_;
            int recoveredValue19 = (arg0 + arg2);
            int recoveredValue20 = this.spr_u201D_;
            int recoveredValue21 = (recoveredValue20 - arg0);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue17), (int)(arg0), (java.lang.Object)(recoveredValue18), (int)(recoveredValue19), (int)(recoveredValue21));
            java.lang.String[] recoveredValue22 = this.spr_u2020_;
            if (((java.lang.Object)(recoveredValue22)) != ((java.lang.Object)(arg1))) {
               java.lang.String[] recoveredValue23 = this.spr_u2020_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue23), (int)(arg0), (int)(arg2));
               int recoveredValue24 = this.spr_u201D_;
               int recoveredValue25 = (recoveredValue24 + arg2);
               this.spr_u201D_ = recoveredValue25;
               return;
            } else {
               java.lang.String[] recoveredValue26 = this.spr_u2020_;
               java.lang.String[] recoveredValue27 = this.spr_u2020_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(0), (java.lang.Object)(recoveredValue27), (int)(arg0), (int)(arg0));
               java.lang.String[] recoveredValue28 = this.spr_u2020_;
               int recoveredValue29 = (arg0 + arg2);
               java.lang.String[] recoveredValue30 = this.spr_u2020_;
               int recoveredValue31 = (arg0 * 2);
               int recoveredValue32 = this.spr_u201D_;
               int recoveredValue33 = (recoveredValue32 - arg0);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue28), (int)(recoveredValue29), (java.lang.Object)(recoveredValue30), (int)(recoveredValue31), (int)(recoveredValue33));
               int recoveredValue34 = this.spr_u201D_;
               int recoveredValue35 = (recoveredValue34 + arg2);
               this.spr_u201D_ = recoveredValue35;
               return;
            }
         }
      } else {
         return;
      }
   }
}
