package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class sprjpm {
   private Hashtable spr_u2031_ = new Hashtable();

   public sprjpm(sprrvm sprrvm) {
      super();
      int j = 0;
      this.spr_u2031_ = new Hashtable();

      for (int i = 0; j != sprrvm.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         spruem spruem = com.spire.presentation.packages.spruem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrvm.spr_u2534_/* $VF was: spr┴ */(i));
         i++;
         this.spr_u257B__u2501_/* $VF was: spr╻━ */(spruem.spr_u2509__u21C6_/* $VF was: spr┉⇆ */(), spruem);
      }
   }

   public sprjpm spr_u246B__u2501_/* $VF was: spr⑫━ */(sprlem sprlem, sprco sprco) {
      sprjpm sprjpm = new sprjpm(this.spr_u2031_);
      sprjpm.spr_u257B__u2501_/* $VF was: spr╻━ */(sprlem, new spruem(sprlem, new sprocn(sprco)));
      return sprjpm;
   }

   public spruem spr_u250F__u2501_/* $VF was: spr┏━ */(sprlem sprlem) {
      Object object;
      return (object = this.spr_u2031_.get(sprlem)) instanceof Vector ? (spruem)((Vector)object).elementAt(0) : (spruem)object;
   }

   public sprjpm(spruem spruem) {
      this.spr_u257B__u2501_/* $VF was: spr╻━ */(spruem.spr_u2509__u21C6_/* $VF was: spr┉⇆ */(), spruem);
   }

   public sprjpm(Hashtable hashtable) {
      this.spr_u2031_ = this.spr_u3027__u222B_/* $VF was: spr〧∫ */(hashtable);
   }

   public sprrvm spr_u2585__u2500_/* $VF was: spr▅─ */(sprlem sprlem) {
      sprrvm sprrvm = new sprrvm();
      Object object;
      Enumeration enumeration;
      if ((object = this.spr_u2031_.get(sprlem)) instanceof Vector) {
         for (Enumeration enumeration1 = enumeration = ((Vector)object).elements(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */((spruem)enumeration.nextElement());
         }
      } else if (object != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */((spruem)object);
      }

      return sprrvm;
   }

   public sprjpm spr_u322E__u20DE__u2500_/* $VF was: spr㈮⃞─ */(sprlem sprlem) {
      sprjpm sprjpm = new sprjpm(this.spr_u2031_);
      sprjpm.spr_u2031_.remove(sprlem);
      return sprjpm;
   }

   public sprrvm spr_u251F__u21C7_/* $VF was: spr┟⇇ */() {
      sprrvm sprrvm = new sprrvm();
      Enumeration enumeration = this.spr_u2031_.elements();

      while (enumeration.hasMoreElements()) {
         Object object;
         if ((object = enumeration.nextElement()) instanceof Vector) {
            Enumeration enumeration1;
            Enumeration enumeration2 = enumeration1 = ((Vector)object).elements();

            while (enumeration2.hasMoreElements()) {
               enumeration2 = enumeration1;
               sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(spruem.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration1.nextElement()));
            }
         } else {
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(spruem.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
         }
      }

      return sprrvm;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 1;
      int l1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int i2 = 5 << 4 ^ 2 << 2 ^ 3;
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

   public sprjpm(sprypm sprypm) {
      this(spridn.spr_u2531__u201C_/* $VF was: spr┱“ */(sprypm.spr_u201C_/* $VF was: spr“ */()));
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      int i = 0;
      Enumeration enumeration = this.spr_u2031_.elements();

      while (enumeration.hasMoreElements()) {
         Object object;
         if ((object = enumeration.nextElement()) instanceof Vector) {
            i += ((Vector)object).size();
         } else {
            i++;
         }
      }

      return i;
   }

   public sprypm spr_u2509__u201D_/* $VF was: spr┉” */() {
      return new sprypm(this.spr_u251F__u21C7_/* $VF was: spr┟⇇ */());
   }

   public sprjpm(spridn spridn) {
      super();
      int j = 0;
      this.spr_u2031_ = new Hashtable();

      for (int i = 0; j != spridn.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         spruem spruem = com.spire.presentation.packages.spruem.spr_u2531__u201C_/* $VF was: spr┱“ */(spridn.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         this.spr_u257B__u2501_/* $VF was: spr╻━ */(spruem.spr_u2509__u21C6_/* $VF was: spr┉⇆ */(), spruem);
      }
   }

   public Hashtable spr_u2046__u222B_/* $VF was: spr⁆∫ */() {
      return this.spr_u3027__u222B_/* $VF was: spr〧∫ */(this.spr_u2031_);
   }

   private void spr_u257B__u2501_(sprlem arg0, spruem arg1) {
      Object var3;
      if ((var3 = this.spr_u2031_.get(arg0)) == null) {
         this.spr_u2031_.put(arg0, arg1);
      } else {
         Vector var4;
         sprjpm var10000;
         if (var3 instanceof spruem) {
            var4 = new Vector();
            var10000 = this;
            var4.addElement(var3);
            var4.addElement(arg1);
         } else {
            var4 = (Vector)var3;
            var10000 = this;
            var4.addElement(arg1);
         }

         var10000.spr_u2031_.put(arg0, var4);
      }
   }

   private Hashtable spr_u3027__u222B_(Hashtable arg0) {
      Hashtable var2 = new Hashtable();
      Enumeration var3;
      Enumeration var10000 = var3 = arg0.keys();

      while(var10000.hasMoreElements()) {
         var10000 = var3;
         Object var4 = var3.nextElement();
         var2.put(var4, arg0.get(var4));
      }

      return var2;
   }
}
