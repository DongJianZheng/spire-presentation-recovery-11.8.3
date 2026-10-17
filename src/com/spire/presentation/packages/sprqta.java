package com.spire.presentation.packages;

public class sprqta {
   public static boolean spr_u2446__u201D_/* $VF was: spr⑆” */(String s) {
      return spr_u2023__u2021_/* $VF was: spr‣‡ */(s) || spr_u233C__u201D_/* $VF was: spr⌼” */(s);
   }

   public static boolean spr_u233A__u201D_/* $VF was: spr⌺” */(String s) {
      if (s.length() == 0) {
         return false;
      }

      int j = 0;
      String s1 = new StringBuilder().insert(0, s).append(":").toString();
      boolean flag = false;

      int k;
      int l;
      for (int i1 = l = 0; i1 < s1.length() && (k = s1.indexOf(58, l)) >= l; i1 = l) {
         if (j == 8) {
            return false;
         }

         if (l != k) {
            String s2 = s1.substring(l, k);
            if (k == s1.length() - 1 && s2.indexOf(46) > 0) {
               if (!spr_u258E__u201D_/* $VF was: spr▎” */(s2)) {
                  return false;
               }

               j++;
            } else {
               int i;
               try {
                  i = Integer.parseInt(s1.substring(l, k), 16);
               } catch (NumberFormatException numberformatexception) {
                  return false;
               }

               if (i < 0 || i > 65535) {
                  return false;
               }
            }
         } else {
            if (k != 1 && k != s1.length() - 1 && flag) {
               return false;
            }

            flag = true;
         }

         j++;
         l = k + 1;
      }

      return j == 8 || flag;
   }

   public static boolean spr_u25A2__u201D_/* $VF was: spr▢” */(String s) {
      return spr_u258E__u201D_/* $VF was: spr▎” */(s) || spr_u233A__u201D_/* $VF was: spr⌺” */(s);
   }

   public static boolean spr_u258E__u201D_/* $VF was: spr▎” */(String s) {
      if (s.length() == 0) {
         return false;
      }

      int j = 0;
      String s1 = new StringBuilder().insert(0, s).append(".").toString();

      int k;
      int l;
      for (int i1 = l = 0; i1 < s1.length() && (k = s1.indexOf(46, l)) > l; i1 = l) {
         if (j == 4) {
            return false;
         }

         int i;
         try {
            i = Integer.parseInt(s1.substring(l, k));
         } catch (NumberFormatException numberformatexception) {
            return false;
         }

         if (i < 0 || i > 255) {
            return false;
         }

         j++;
         l = k + 1;
      }

      return j == 4;
   }

   public static boolean spr_u233C__u201D_/* $VF was: spr⌼” */(String s) {
      int i;
      String s1 = s.substring((i = s.indexOf("/")) + 1);
      return i > 0 && spr_u233A__u201D_/* $VF was: spr⌺” */(s.substring(0, i)) && (spr_u233A__u201D_/* $VF was: spr⌺” */(s1) || spr_u215F__u201D_/* $VF was: spr⅟” */(s1, 128));
   }

   public static boolean spr_u2023__u2021_/* $VF was: spr‣‡ */(String s) {
      int i;
      String s1 = s.substring((i = s.indexOf("/")) + 1);
      return i > 0 && spr_u258E__u201D_/* $VF was: spr▎” */(s.substring(0, i)) && (spr_u258E__u201D_/* $VF was: spr▎” */(s1) || spr_u215F__u201D_/* $VF was: spr⅟” */(s1, 32));
   }

   private static /* synthetic */ boolean spr_u215F__u201D_(String arg0, int arg1) {
        try {
            int n = Integer.parseInt(arg0);
            return n >= 0 && n <= arg1;
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
    }
}
