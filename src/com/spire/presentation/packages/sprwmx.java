package com.spire.presentation.packages;

import java.util.Iterator;

public abstract class sprwmx extends sprppx {
   private boolean spr_u201D_;
   private sprvrx spr_u2031_ = new sprvrx(10);

   @Override
   public String toString() {
      StringBuilder a;
      StringBuilder stringbuilder1 = a = new StringBuilder();
      String s = sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("%c#s\r'?!*Y");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = this.getClass().getName();
      sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder1, s, aobject);
      int ax = 0;

      for (int j = ax; j < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); j = ax) {
         s = sprqhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fuyO");
         aobject = new Object[1];
         flag = true;
         Object object = this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(ax);
         ax++;
         aobject[0] = object;
         sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(a, s, aobject);
      }

      s = sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("%c#s\u001b=:Y");
      aobject = new Object[1];
      flag = true;
      aobject[0] = this.getClass().getName();
      sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(a, s, aobject);
      return a.toString();
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      sprujo sprujox = sprujo;
      long a = sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */();

      while (sprujox.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() < a) {
         sprujox = sprujo;
         sprppx sprppx = sprryx.spr_u2500__u2587_/* $VF was: spr─▇ */(sprujo, this);
         this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprppx);
      }
   }

   public sprppx spr_u2122__u2556_/* $VF was: spr™╖ */(int i) {
      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = ++a) {
         sprppx ax;
         if ((ax = (sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2583_/* $VF was: spr▃ */() == i) {
            return ax.spr_u2510__u2585_/* $VF was: spr┐▅ */();
         }
      }

      return null;
   }

   public void spr_u2536__u2584_/* $VF was: spr┶▄ */() {
   }

   public void spr_u215B__u2584_/* $VF was: spr⅛▄ */(sprppx sprppx) {
      int[] a = this.spr_u233E__u2556_/* $VF was: spr⌾╖ */();
      byte b1 = 0;
      sprppx.spr_u2510__u2584_/* $VF was: spr┐▄ */(this);

      byte ax;
      for (ax = 0;
         b1 + 1 < a.length
            && (
               a[ax] != (sprppx.spr_u2583_/* $VF was: spr▃ */() & 65535)
                  || a[ax + 1] != Integer.MAX_VALUE && a[ax + 1] != sprppx.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */()
            );
         b1 = ax
      ) {
         ax += 2;
      }

      if (ax + 1 >= a.length) {
         this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprppx);
      } else {
         int i = 0;
         int j = 0;

         while (i < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size()) {
            sprppx sprppxx = (sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
            if (a[j] == (sprppxx.spr_u2583_/* $VF was: spr▃ */() & 65535)
               && (a[j + 1] == Integer.MAX_VALUE || a[j + 1] == sprppxx.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */())) {
               i++;
            } else {
               int axx;
               for (int l = axx = j + 2;
                  l + 1 < a.length
                     && (
                        a[axx] != (sprppxx.spr_u2583_/* $VF was: spr▃ */() & 65535)
                           || a[axx + 1] != Integer.MAX_VALUE && a[axx + 1] != sprppxx.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */()
                     );
                  l = axx
               ) {
                  axx += 2;
               }

               if (axx + 1 >= a.length) {
                  this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u2328__u00A9_/* $VF was: spr⌨© */(i, sprppx);
                  return;
               }

               if (axx > ax) {
                  this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u2328__u00A9_/* $VF was: spr⌨© */(i, sprppx);
                  return;
               }

               j = axx;
            }
         }

         this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprppx);
      }
   }

   public sprvrx spr_u251F__u2556_/* $VF was: spr┟╖ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() throws Exception {
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = ++a) {
         sprppx ax;
         if (!((ax = (sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)) instanceof sprmhy)
            || ((sprmhy)ax).spr_u251F__u2556_/* $VF was: spr┟╖ */().size() != 0) {
            i += ax.spr_u222B__u2518_/* $VF was: spr∫┘ */() + 8;
         }
      }

      return i;
   }

   public Object[] spr_u2509__u2585_/* $VF was: spr┉▅ */() {
      return this.spr_u2031_.size() > 0 ? this.spr_u2031_.toArray() : null;
   }

   public sprwmx(int i) {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)15);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(i);
   }

   public sprwmx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)15);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(0);
   }

   public void spr_u2587__u2584_/* $VF was: spr▇▄ */(boolean i) {
      if (!(this.spr_u201D_ = (boolean)i)) {
         this.spr_u2536__u2584_/* $VF was: spr┶▄ */();
      }
   }

   public static com.spire.presentation.packages.sprvrx spr_u21C7__u2585_(com.spire.presentation.packages.sprwmx arg0, int arg1) {
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = ((com.spire.presentation.packages.sprwmx)(arg0)).spr_u251F__u2556_();
      com.spire.presentation.packages.sprwmx.spr_u2511__u2584_((java.lang.Iterable)(recoveredValue3), (int)(arg1), (com.spire.presentation.packages.sprvrx)(recoveredValue2));
      return (com.spire.presentation.packages.sprvrx)(recoveredValue2);
   }

   public sprcby spr_u2505__u2584_/* $VF was: spr┅▄ */(short i) {
      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = ++a) {
         if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a) instanceof sprcby
            && ((sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() == i) {
            return (sprcby)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a);
         }
      }

      return null;
   }

   public int[] spr_u233E__u2556_/* $VF was: spr⌾╖ */() {
      throw new UnsupportedOperationException();
   }

   public sprppx spr_u258C__u2557_/* $VF was: spr▌╗ */(int i, short j) {
      int a;
      for (int l = a = 0; l < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); l = ++a) {
         sprppx ax;
         if ((ax = (sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2583_/* $VF was: spr▃ */() == i
            && ax.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() == j) {
            return ax.spr_u2510__u2585_/* $VF was: spr┐▅ */();
         }
      }

      return null;
   }

   @Override
   public void spr_u232B__u2543_/* $VF was: spr⌫╃ */(sprsaa sprsaa) {
      Iterator a;
      if (sprsaa != null) {
         for (Iterator iterator1 = a = this.spr_u251F__u2556_/* $VF was: spr┟╖ */().iterator(); iterator1.hasNext(); iterator1 = a) {
            ((sprppx)a.next()).spr_u232B__u2543_/* $VF was: spr⌫╃ */(sprsaa);
         }
      }
   }

   public boolean spr_u3180__u2584_/* $VF was: sprㆀ▄ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      int a;
      for (int j = a = 0; j < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); j = ++a) {
         sprppx ax;
         if (!((ax = (sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)) instanceof sprmhy)
            || ((sprmhy)ax).spr_u251F__u2556_/* $VF was: spr┟╖ */().size() != 0) {
            ((sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
         }
      }
   }

   public sprppx spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprppx)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   private static void spr_u2511__u2584_(java.lang.Iterable arg0, int arg1, com.spire.presentation.packages.sprvrx arg2) {
      java.util.Iterator recoveredValue0 = ((java.lang.Iterable)(arg0)).iterator();
      java.util.Iterator recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Iterator)(recoveredValue1)).hasNext();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Iterator)(recoveredValue1)).next();
            com.spire.presentation.packages.sprppx recoveredValue5 = (com.spire.presentation.packages.sprppx)((java.lang.Object)(recoveredValue4));
            com.spire.presentation.packages.sprppx recoveredValue6 = recoveredValue5;
            int recoveredValue7 = ((com.spire.presentation.packages.sprppx)(recoveredValue5)).spr_u2583_();
            if (recoveredValue7 != arg1) {
               java.lang.Class recoveredValue8 = com.spire.presentation.packages.sprwmx.class;
               java.lang.Object recoveredValue9 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue6), (java.lang.Class)(recoveredValue8));
               com.spire.presentation.packages.sprppx recoveredValue10 = (com.spire.presentation.packages.sprppx)((java.lang.Object)(recoveredValue9));
               com.spire.presentation.packages.sprppx recoveredValue11 = recoveredValue10;
               if (recoveredValue10 == null) {
                  continue looprecoveredValue2;
               } else {
                  com.spire.presentation.packages.sprwmx recoveredValue12 = (com.spire.presentation.packages.sprwmx)((java.lang.Object)(recoveredValue11));
                  com.spire.presentation.packages.sprvrx recoveredValue13 = ((com.spire.presentation.packages.sprwmx)(recoveredValue12)).spr_u251F__u2556_();
                  com.spire.presentation.packages.sprwmx.spr_u2511__u2584_((java.lang.Iterable)(recoveredValue13), (int)(arg1), (com.spire.presentation.packages.sprvrx)(arg2));
                  continue looprecoveredValue2;
               }
            } else {
               boolean recoveredValue14 = ((com.spire.presentation.packages.sprvrx)(arg2)).add((java.lang.Object)(recoveredValue6));
               continue looprecoveredValue2;
            }
         }
      }
   }
}
