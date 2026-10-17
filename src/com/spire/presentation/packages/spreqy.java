package com.spire.presentation.packages;

@sprtea
public class spreqy<Type1, Type2> {
   private sprtyo spr_u201D_ = new sprtyo();
   private sprtyo spr_u2031_ = new sprtyo();

   public void spr_u2504__u2521_/* $VF was: spr┄┡ */(Type1 object, Type2 object1) {
      boolean a = this.spr_u201D_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(object);
      boolean i = this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(object1);
      if (!a) {
         this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(object, object1);
      }

      if (!i) {
         this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(object1, object);
      }
   }

   public Type2 spr_u00AE__u258E_/* $VF was: spr®▎ */(Type1 object) {
      return (Type2)this.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(object);
   }

   public boolean spr_u06E9__u258F_/* $VF was: spr۩▏ */(Type2 object) {
      return this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(object);
   }

   @sprtea
   public spreqy() {
   }

   @sprtea
   public spreqy(Type1[] aobject, Type2[] aobject1) {
      int a;
      for (int j = a = aobject.length - 1; j >= 0; j = a) {
         this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(aobject[a], aobject1[a]);
         this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(aobject1[a], aobject[a--]);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 5 << 1;
      int k1 = 5 << 3 ^ 4;
      int l1 = (2 ^ 5) << 3 ^ 2;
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

   public Type1 spr_u322D__u20DF__u258E_/* $VF was: spr㈭⃟▎ */(Type2 object) {
      return (Type1)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(object);
   }

   public Type2 spr_u2444__u258F_/* $VF was: spr⑄▏ */(Type1 object, Type2 object1) {
      Object object2 = null;

      try {
         return (Type2)((object2 = this.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(object)) == null ? object1 : object2);
      } catch (Exception exception) {
         return (Type2)object1;
      }
   }

   public boolean spr_u257B__u258E_/* $VF was: spr╻▎ */(Type1 object) {
      return this.spr_u201D_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(object);
   }

   public Type1 spr_u250C__u258E_/* $VF was: spr┌▎ */(Type2 object, Type1 object1) {
      Object object2 = null;

      try {
         return (Type1)((object2 = this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(object)) == null ? object1 : object2);
      } catch (Exception exception) {
         return (Type1)object1;
      }
   }
}
