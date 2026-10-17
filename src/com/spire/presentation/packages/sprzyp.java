package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcea;
import com.spire.presentation.packages.sprfga;
import com.spire.presentation.packages.sprhaa;
import com.spire.presentation.packages.sprhfq;
import com.spire.presentation.packages.sprlka;
import com.spire.presentation.packages.sprnbq;
import com.spire.presentation.packages.sprufq;
import com.spire.presentation.packages.sprvaa;
import com.spire.presentation.packages.sprwiq;
import com.spire.presentation.packages.sprxdq;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class sprzyp implements sprvaa, Cloneable {
   private List<sprcea> spr_u00B6_;
   private int spr_u201C_;
   private static final double spr_u2018_ = -1.0;
   private boolean spr_u2020_;
   public static final sprzyp spr_u2026_ = new sprzyp();
   private boolean spr_u203C_;
   private double spr_u201D_ = -1.0;
   private List<sprcea> spr_u2031_;

   @Override
   public <T> sprhfq<T> spr_u2327__u00AE_/* $VF was: spr⌧® */(sprxdq sprxdq, sprwiq<T> sprwiq) {
      Class oclass = sprwiq.spr_u253B__u2530_/* $VF was: spr┻┰ */();
      boolean flag;
      boolean flag1 = (flag = this.spr_u3027__u2533_/* $VF was: spr〧┳ */(oclass)) || this.spr_u2243__u2531_/* $VF was: spr≃┱ */(oclass, true);
      boolean flag2 = flag || this.spr_u2243__u2531_/* $VF was: spr≃┱ */(oclass, false);
      return !flag1 && !flag2 ? null : new sprufq(this, flag2, flag1, sprxdq, sprwiq);
   }

   public boolean spr_u222E__u2531_/* $VF was: spr∮┱ */(Field field, boolean i) {
      if ((this.spr_u201C_ & field.getModifiers()) != 0) {
         return true;
      }

      if (this.spr_u201D_ != -1.0 && !this.spr_u2020__u2532_/* $VF was: spr†┲ */(field.getAnnotation(sprhaa.class), field.getAnnotation(sprlka.class))) {
         return true;
      }

      if (field.isSynthetic()) {
         return true;
      }

      sprfga sprfga;
      if (!this.spr_u203C_ || (sprfga = field.getAnnotation(sprfga.class)) != null && (i ? sprfga.spr_u2326__u00AE_/* $VF was: spr⌦® */() : sprfga.spr_u2556__u00AE_/* $VF was: spr╖® */())) {
         if (!this.spr_u2020_ && this.spr_u2530__u2532_/* $VF was: spr┰┲ */(field.getType())) {
            return true;
         }

         if (this.spr_u2543__u2532_/* $VF was: spr╃┲ */(field.getType())) {
            return true;
         }

         List list = i ? this.spr_u2031_ : this.spr_u00B6_;
         if (!list.isEmpty()) {
            sprnbq sprnbq = new sprnbq(field);
            Iterator iterator = list.iterator();

            while (iterator.hasNext()) {
               if (((sprcea)iterator.next()).spr_u21AE__u00AE_/* $VF was: spr↮® */(sprnbq)) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public sprzyp spr_u2122__u2042_/* $VF was: spr™⁂ */() {
      try {
         return (sprzyp)super.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new AssertionError(clonenotsupportedexception);
      }
   }

   public sprzyp spr_u250D__u2532_/* $VF was: spr┍┲ */() {
      sprzyp sprzyp = this.spr_u2122__u2042_/* $VF was: spr™⁂ */();
      sprzyp.spr_u2020_ = false;
      return sprzyp;
   }

   public sprzyp spr_u2578__u2532_/* $VF was: spr╸┲ */(int... aint) {
      sprzyp sprzyp = this.spr_u2122__u2042_/* $VF was: spr™⁂ */();
      sprzyp.spr_u201C_ = 0;
      int[] aint1 = aint;
      int i = aint.length;

      int j;
      for (int l = j = 0; l < i; l = j) {
         int k = aint1[j];
         j++;
         sprzyp.spr_u201C_ |= k;
      }

      return sprzyp;
   }

   public sprzyp spr_uFE3B__u2531_/* $VF was: spr︻┱ */(double d0) {
      sprzyp sprzyp = this.spr_u2122__u2042_/* $VF was: spr™⁂ */();
      sprzyp.spr_u201D_ = d0;
      return sprzyp;
   }

   public sprzyp spr_u2529__u2532_/* $VF was: spr┩┲ */() {
      sprzyp sprzyp = this.spr_u2122__u2042_/* $VF was: spr™⁂ */();
      sprzyp.spr_u203C_ = true;
      return sprzyp;
   }

   public sprzyp() {
      this.spr_u201C_ = 136;
      this.spr_u2020_ = true;
      this.spr_u2031_ = Collections.emptyList();
      this.spr_u00B6_ = Collections.emptyList();
   }

   public boolean spr_u215A__u2532_/* $VF was: spr⅚┲ */(Class<?> oclass, boolean i) {
      return this.spr_u3027__u2533_/* $VF was: spr〧┳ */(oclass) || this.spr_u2243__u2531_/* $VF was: spr≃┱ */(oclass, (boolean)i);
   }

   public sprzyp spr_u2508__u2532_/* $VF was: spr┈┲ */(sprcea sprcea, boolean i, boolean j) {
      sprzyp sprzyp = this.spr_u2122__u2042_/* $VF was: spr™⁂ */();
      if (i) {
         sprzyp.spr_u2031_ = new ArrayList<>(this.spr_u2031_);
         sprzyp.spr_u2031_.add(sprcea);
      }

      if (j) {
         sprzyp.spr_u00B6_ = new ArrayList<>(this.spr_u00B6_);
         sprzyp.spr_u00B6_.add(sprcea);
      }

      return sprzyp;
   }

   private boolean spr_u2243__u2531_(Class<?> arg0, boolean arg1) {
      List var3 = arg1 ? this.spr_u2031_ : this.spr_u00B6_;
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         if (((sprcea)var4.next()).spr_u258D__u00A9_(arg0)) {
            return true;
         }
      }

      return false;
   }

   private boolean spr_u3027__u2533_(Class<?> arg0) {
      if (this.spr_u201D_ != (double)-1.0F && !this.spr_u2020__u2532_((sprhaa)arg0.getAnnotation(sprhaa.class), (sprlka)arg0.getAnnotation(sprlka.class))) {
         return true;
      } else if (!this.spr_u2020_ && this.spr_u2530__u2532_(arg0)) {
         return true;
      } else {
         return this.spr_u2543__u2532_(arg0);
      }
   }

   private /* synthetic */ boolean spr_u2020__u2532_(sprhaa arg0, sprlka arg1) {
        return this.spr_u215C__u2533_(arg0) && this.spr_u2553__u2532_(arg1);
    }

   private /* synthetic */ boolean spr_u2530__u2532_(Class<?> arg0) {
        return arg0.isMemberClass() && !this.spr_u3027__u2532_(arg0);
    }

   private /* synthetic */ boolean spr_u2543__u2532_(Class<?> arg0) {
        return !Enum.class.isAssignableFrom(arg0) && (arg0.isAnonymousClass() || arg0.isLocalClass());
    }

   private boolean spr_u2553__u2532_(com.spire.presentation.packages.sprlka arg0) {
      if (arg0 == null) {
         return ((1 & 1) != 0);
      } else {
         double recoveredValue0 = ((com.spire.presentation.packages.sprlka)(arg0)).spr_u2522__u00AE_();
         double recoveredValue1 = this.spr_u201D_;
         int recoveredValue2 = (recoveredValue0 < recoveredValue1 ? -1 : recoveredValue0 == recoveredValue1 ? 0 : 1);
         if (recoveredValue2 > 0) {
            return ((1 & 1) != 0);
         } else {
            return ((0 & 1) != 0);
         }
      }
   }

   private boolean spr_u215C__u2533_(com.spire.presentation.packages.sprhaa arg0) {
      if (arg0 == null) {
         return ((1 & 1) != 0);
      } else {
         double recoveredValue0 = ((com.spire.presentation.packages.sprhaa)(arg0)).spr_u2522__u00AE_();
         double recoveredValue1 = this.spr_u201D_;
         int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
         if (recoveredValue2 <= 0) {
            return ((1 & 1) != 0);
         } else {
            return ((0 & 1) != 0);
         }
      }
   }

   private boolean spr_u3027__u2532_(java.lang.Class<?> arg0) {
      int recoveredValue0 = ((java.lang.Class)(arg0)).getModifiers();
      int recoveredValue1 = (recoveredValue0 & 8);
      if (recoveredValue1 == 0) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprzyp recoveredValue0 = ((com.spire.presentation.packages.sprzyp)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
