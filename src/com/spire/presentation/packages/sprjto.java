package com.spire.presentation.packages;


import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtvp;
@sprtea
public abstract class sprjto {
   public String spr_u222F__u251A_/* $VF was: spr∯┚ */(int i, boolean j) {
      int k = i - 1;
      return j ? this.spr_u2529__u251A_/* $VF was: spr┩┚ */()[k] : this.spr_u224C__u251A_/* $VF was: spr≌┚ */()[k];
   }

   @sprtea
   public abstract String spr_u2502__u2516_/* $VF was: spr│┖ */(boolean flag);

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 2;
      int l1 = 3 << 3 ^ 3;
      int i2 = (2 ^ 5) << 4 ^ 3;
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

   public abstract String[] spr_u2327__u2516_/* $VF was: spr⌧┖ */();

   @sprtea
   public void spr_u25CF__u2516_/* $VF was: spr●┖ */(StringBuilder stringbuilder) {
      sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, this.spr_u250E__u2516_/* $VF was: spr┎┖ */());
   }

   @sprtea
   public abstract void spr_u2122__u2516_/* $VF was: spr™┖ */(
      StringBuilder stringbuilder, int i, boolean flag, boolean flag1, boolean flag2, boolean flag3, boolean flag4, sprtvp sprtvp, int j
   );

   public abstract String[] spr_u2529__u251A_/* $VF was: spr┩┚ */();

   public void spr_u2121__u2516_/* $VF was: spr℡┖ */(StringBuilder stringbuilder, int i, int j, int k, boolean l, boolean i1, boolean j1, boolean k1, sprtvp sprtvp, int l1) {
      boolean flag = this.spr_u2522__u251A_/* $VF was: spr┢┚ */((boolean)l, (boolean)i1);
      String s = !l && !this.spr_u2556__u2516_/* $VF was: spr╖┖ */() ? this.spr_u2528__u2026_/* $VF was: spr┨… */() : this.spr_u2535__u251A_/* $VF was: spr┵┚ */();
      String s1 = !this.spr_u2556__u2516_/* $VF was: spr╖┖ */()
         ? new StringBuilder()
            .insert(0, this.spr_u2021__u251A_/* $VF was: spr‡┚ */(i, (boolean)l))
            .append(s)
            .append(this.spr_u222F__u251A_/* $VF was: spr∯┚ */(j, (boolean)l))
            .toString()
         : new StringBuilder().insert(0, this.spr_u222F__u251A_/* $VF was: spr∯┚ */(j, true)).append(s).append(this.spr_u2021__u251A_/* $VF was: spr‡┚ */(i, (boolean)l)).toString();
      spr_u2511__u251A_/* $VF was: spr┑┚ */(stringbuilder, s1, true, flag ? this.spr_u251A__u251A_/* $VF was: spr┚┚ */() : this.spr_u2528__u2026_/* $VF was: spr┨… */());
   }

   public void spr_uFE34__u251A_/* $VF was: spr︴┚ */(StringBuilder stringbuilder, int i, int j, boolean k, boolean l, boolean i1, boolean j1, sprtvp sprtvp, int k1) {
      boolean flag = this.spr_u2522__u251A_/* $VF was: spr┢┚ */((boolean)k, (boolean)l);
      String s = i == 1 && this.spr_u2556__u2516_/* $VF was: spr╖┖ */() && k & !i1
         ? sprovja.spr_u2156__u201C_/* $VF was: spr⅖“ */("*K!Q")
         : this.spr_u222F__u251A_/* $VF was: spr∯┚ */(i, (boolean)k);
      spr_u2511__u251A_/* $VF was: spr┑┚ */(stringbuilder, s, true, flag ? this.spr_u2535__u251A_/* $VF was: spr┵┚ */() : this.spr_u2528__u2026_/* $VF was: spr┨… */());
   }

   public abstract String spr_u250E__u2516_/* $VF was: spr┎┖ */();

   @sprtea
   public void spr_u2243__u2516_/* $VF was: spr≃┖ */(StringBuilder stringbuilder, String s, boolean i) {
      spr_u2511__u251A_/* $VF was: spr┑┚ */(stringbuilder, s, (boolean)i, this.spr_u2528__u2026_/* $VF was: spr┨… */());
   }

   public void spr_u2156__u2516_/* $VF was: spr⅖┖ */(StringBuilder stringbuilder, int i, int j, boolean k, boolean l, boolean i1, boolean j1, sprtvp sprtvp, int k1) {
      this.spr_u2243__u2516_/* $VF was: spr≃┖ */(stringbuilder, this.spr_u2021__u251A_/* $VF was: spr‡┚ */(i, (boolean)k), true);
   }

   @sprtea
   public boolean spr_u25D0__u2516_/* $VF was: spr◐┖ */() {
      return false;
   }

   @sprtea
   public abstract String spr_u2526__u251A_/* $VF was: spr┦┚ */();

   public String spr_u251A__u251A_/* $VF was: spr┚┚ */() {
      return " ";
   }

   @sprtea
   public String spr_u2339__u251A_/* $VF was: spr⌹┚ */(int i, boolean j) {
      return "";
   }

   public abstract String[] spr_u224C__u251A_/* $VF was: spr≌┚ */();

   public static void spr_u2511__u251A_/* $VF was: spr┑┚ */(StringBuilder stringbuilder, String s, boolean i, String s1) {
      if (i && stringbuilder.length() != 0) {
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, s1);
      }

      sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, s);
   }

   public String spr_u2021__u251A_/* $VF was: spr‡┚ */(int i, boolean j) {
      int k = i - 2;
      return j ? this.spr_u2327__u2516_/* $VF was: spr⌧┖ */()[k] : this.spr_u2543__u2516_/* $VF was: spr╃┖ */()[k];
   }

   @sprtea
   public String spr_u2506__u2516_/* $VF was: spr┆┖ */(int i, boolean j) {
      return "";
   }

   @sprtea
   public abstract String spr_u233A__u2516_/* $VF was: spr⌺┖ */(int i, boolean flag, int j, sprtvp sprtvp);

   public boolean spr_u2556__u2516_/* $VF was: spr╖┖ */() {
      return false;
   }

   @sprtea
   public abstract boolean spr_u2517__u251A_/* $VF was: spr┗┚ */();

   @sprtea
   public boolean spr_u222F__u2516_/* $VF was: spr∯┖ */() {
      return false;
   }

   public static boolean spr_u201C__u251A_/* $VF was: spr“┚ */(sprtvp sprtvp, int i) {
      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (sprtvp.spr_u2534_/* $VF was: spr┴ */(j) != 0) {
            return false;
         }
      }

      return true;
   }

   public abstract String[] spr_u2543__u2516_/* $VF was: spr╃┖ */();

   public String spr_u2528__u2026_/* $VF was: spr┨… */() {
      return " ";
   }

   public String spr_u2535__u251A_/* $VF was: spr┵┚ */() {
      return "-";
   }

   @sprtea
   public void spr_u251C__u251A_/* $VF was: spr├┚ */(StringBuilder stringbuilder, int i, int j, boolean k, boolean l, boolean i1, boolean j1, sprtvp sprtvp, int k1) {
      if (i < 20) {
         if (i > 0) {
            this.spr_uFE34__u251A_/* $VF was: spr︴┚ */(stringbuilder, i, j, (boolean)k, (boolean)l, (boolean)i1, (boolean)j1, sprtvp, k1);
            return;
         }
      } else {
         int l1 = i / 10;
         if ((i = i - 10 * l1) == 0) {
            this.spr_u2156__u2516_/* $VF was: spr⅖┖ */(stringbuilder, l1, j, (boolean)k, (boolean)l, (boolean)i1, (boolean)j1, sprtvp, k1);
            return;
         }

         this.spr_u2121__u2516_/* $VF was: spr℡┖ */(stringbuilder, l1, i, j, (boolean)k, (boolean)l, (boolean)i1, (boolean)j1, sprtvp, k1);
      }
   }

   @sprtea
   public boolean spr_u258E__u2516_/* $VF was: spr▎┖ */(boolean i, int j, sprtvp sprtvp, int k) {
      return i || !this.spr_u250C__u2516_/* $VF was: spr┌┖ */(j);
   }

   @sprtea
   public boolean spr_u250C__u2516_/* $VF was: spr┌┖ */(int i) {
      return false;
   }

   private /* synthetic */ boolean spr_u2522__u251A_(boolean arg0, boolean arg1) {
        return arg1 && arg0 && !this.spr_u2556__u2516_();
    }
}
