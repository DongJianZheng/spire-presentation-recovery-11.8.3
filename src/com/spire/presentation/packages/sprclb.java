package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprclb extends sprwtb {
   public static final BigInteger spr_u2018_ = sprrsb.spr_u201D_;
   public int[] spr_u2031_;

   @Override
   public sprwtb spr_u2587__u203B_/* $VF was: spr▇※ */(sprwtb sprwtb) {
      int[] aint = sprkjb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprqqb.spr_u2247__u203B_/* $VF was: spr≇※ */(this.spr_u2031_, ((sprclb)sprwtb).spr_u2031_, aint);
      return new sprclb(aint);
   }

   @Override
   public sprwtb spr_u233A_/* $VF was: spr⌺ */() {
      int[] aint = sprkjb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprfob.spr_u2020__u203C_/* $VF was: spr†‼ */(sprqqb.spr_u2026_, this.spr_u2031_, aint);
      return new sprclb(aint);
   }

   @Override
   public BigInteger spr_u2158__u203C_/* $VF was: spr⅘‼ */() {
      return sprkjb.spr_u2580__u2042_/* $VF was: spr▀⁂ */(this.spr_u2031_);
   }

   @Override
   public int hashCode() {
      return spr_u2018_.hashCode() ^ sprzra.spr_u2505__u2021_/* $VF was: spr┅‡ */(this.spr_u2031_, 0, 7);
   }

   @Override
   public sprwtb spr_u2525__u203C_/* $VF was: spr┥‼ */(sprwtb sprwtb) {
      int[] aint = sprkjb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprqqb.spr_u2542__u203C_/* $VF was: spr╂‼ */(this.spr_u2031_, ((sprclb)sprwtb).spr_u2031_, aint);
      return new sprclb(aint);
   }

   @Override
   public sprwtb spr_u2592__u203C_/* $VF was: spr▒‼ */() {
      int[] aint = sprkjb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprqqb.spr_u2512__u203C_/* $VF was: spr┒‼ */(this.spr_u2031_, aint);
      return new sprclb(aint);
   }

   @Override
   public sprwtb spr_u258D__u203B_/* $VF was: spr▍※ */(sprwtb sprwtb) {
      int[] aint = sprkjb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprqqb.spr_u258D__u203C_/* $VF was: spr▍‼ */(this.spr_u2031_, ((sprclb)sprwtb).spr_u2031_, aint);
      return new sprclb(aint);
   }

   @Override
   public sprwtb spr_u00AE__u2030_/* $VF was: spr®‰ */() {
      int[] aint = sprkjb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprqqb.spr_u2515__u203C_/* $VF was: spr┕‼ */(this.spr_u2031_, aint);
      return new sprclb(aint);
   }

   public sprclb(BigInteger biginteger) {
      if (biginteger != null && biginteger.signum() >= 0 && biginteger.compareTo(spr_u2018_) < 0) {
         this.spr_u2031_ = sprqqb.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger);
      } else {
         throw new IllegalArgumentException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("j&dg~sw&{hdg~ov&ti`&AcqV 4&T#@{c~bWjwkwhf"));
      }
   }

   @Override
   public sprwtb spr_u2505__u203C_/* $VF was: spr┅‼ */() {
      int[] aint = this.spr_u2031_;
      if (!sprkjb.spr_u2526__u2042_/* $VF was: spr┦⁂ */(this.spr_u2031_) && !sprkjb.spr_u21A1__u203B_/* $VF was: spr↡※ */(aint)) {
         int[] aint1 = sprkjb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         sprqqb.spr_u2515__u203C_/* $VF was: spr┕‼ */(aint, aint1);
         int[] aint2 = sprfob.spr_u3027__u203B_/* $VF was: spr〧※ */(sprqqb.spr_u2026_);
         int[] aint3 = sprkjb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         if (!spr_u215C__u203B_/* $VF was: spr⅜※ */(aint)) {
            return null;
         }

         int[] aint4 = aint1;

         while (!spr_u2154__u203C_/* $VF was: spr⅔‼ */(aint4, aint2, aint3)) {
            aint4 = aint1;
            sprqqb.spr_u2512__u203C_/* $VF was: spr┒‼ */(aint2, aint2);
         }

         sprqqb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint3, aint2);
         return sprkjb.spr_u251F__u2042_/* $VF was: spr┟⁂ */(aint, aint2) ? new sprclb(aint3) : null;
      } else {
         return this;
      }
   }

   @Override
   public boolean spr_u251C__u203C_/* $VF was: spr├‼ */() {
      return sprkjb.spr_u2592__u2042_/* $VF was: spr▒⁂ */(this.spr_u2031_, 0) == 1;
   }

   @Override
   public String spr_u2155__u203B_/* $VF was: spr⅕※ */() {
      return sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("H<x\t)k/\u000b*\u001fr<w=");
   }

   @Override
   public boolean spr_u224C_/* $VF was: spr≌ */() {
      return sprkjb.spr_u21A1__u203B_/* $VF was: spr↡※ */(this.spr_u2031_);
   }

   public sprclb(int[] aint) {
      this.spr_u2031_ = aint;
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return spr_u2018_.bitLength();
   }

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      return sprkjb.spr_u2526__u2042_/* $VF was: spr┦⁂ */(this.spr_u2031_);
   }

   @Override
   public sprwtb spr_u2584__u2021_/* $VF was: spr▄‡ */() {
      int[] aint = sprkjb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprqqb.spr_u2327__u203B_/* $VF was: spr⌧※ */(this.spr_u2031_, aint);
      return new sprclb(aint);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprclb)) {
         return false;
      }

      sprclb sprclb = (sprclb)object;
      return sprkjb.spr_u251F__u2042_/* $VF was: spr┟⁂ */(this.spr_u2031_, sprclb.spr_u2031_);
   }

   @Override
   public sprwtb spr_u2582__u203B_/* $VF was: spr▂※ */(sprwtb sprwtb) {
      int[] aint = sprkjb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprfob.spr_u2020__u203C_/* $VF was: spr†‼ */(sprqqb.spr_u2026_, ((sprclb)sprwtb).spr_u2031_, aint);
      sprqqb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint, this.spr_u2031_, aint);
      return new sprclb(aint);
   }

   public sprclb() {
      this.spr_u2031_ = sprkjb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
   }

   private static boolean spr_u215C__u203B_(int[] arg0) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprkjb.spr_u2447__u203B_();
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = com.spire.presentation.packages.sprkjb.spr_u2447__u203B_();
      int[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprkjb.spr_u2242__u203B_((int[])(arg0), (int[])(recoveredValue1));
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= 7) {
            com.spire.presentation.packages.sprqqb.spr_u2534__u203C_((int[])(recoveredValue1), (int)(95), (int[])(recoveredValue1));
            boolean recoveredValue8 = com.spire.presentation.packages.sprkjb.spr_u21A1__u203B_((int[])(recoveredValue1));
            return recoveredValue8;
         } else {
            com.spire.presentation.packages.sprkjb.spr_u2242__u203B_((int[])(recoveredValue1), (int[])(recoveredValue3));
            int recoveredValue9 = (1 << recoveredValue5);
            int recoveredValue10 = recoveredValue5 + (1);
            com.spire.presentation.packages.sprqqb.spr_u2534__u203C_((int[])(recoveredValue1), (int)(recoveredValue9), (int[])(recoveredValue1));
            com.spire.presentation.packages.sprqqb.spr_u258D__u203C_((int[])(recoveredValue1), (int[])(recoveredValue3), (int[])(recoveredValue1));
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue5 = recoveredValue11;
            recoveredValue6 = recoveredValue12;
            continue looprecoveredValue7;
         }
      }
   }

   private static boolean spr_u2154__u203C_(int[] arg0, int[] arg1, int[] arg2) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprkjb.spr_u2447__u203B_();
      int[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprkjb.spr_u2242__u203B_((int[])(arg1), (int[])(recoveredValue1));
      int[] recoveredValue2 = com.spire.presentation.packages.sprkjb.spr_u2447__u203B_();
      int[] recoveredValue3 = recoveredValue2;
      recoveredValue2[0] = 1;
      int[] recoveredValue4 = com.spire.presentation.packages.sprkjb.spr_u2447__u203B_();
      int[] recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprclb.spr_u257F__u203C_((int[])(arg0), (int[])(recoveredValue1), (int[])(recoveredValue3), (int[])(recoveredValue5), (int[])(arg2));
      int[] recoveredValue6 = com.spire.presentation.packages.sprkjb.spr_u2447__u203B_();
      int[] recoveredValue7 = recoveredValue6;
      int[] recoveredValue8 = com.spire.presentation.packages.sprkjb.spr_u2447__u203B_();
      int[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 1;
      int recoveredValue11 = (int)(recoveredValue10);
      int recoveredValue12 = (int)(1);
      looprecoveredValue13: while (true) {
         if (recoveredValue12 >= 96) {
            return ((0 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprkjb.spr_u2242__u203B_((int[])(recoveredValue1), (int[])(recoveredValue7));
            com.spire.presentation.packages.sprkjb.spr_u2242__u203B_((int[])(recoveredValue3), (int[])(recoveredValue9));
            com.spire.presentation.packages.sprclb.spr_u250B__u203C_((int[])(recoveredValue1), (int[])(recoveredValue3), (int[])(recoveredValue5), (int[])(arg2));
            boolean recoveredValue14 = com.spire.presentation.packages.sprkjb.spr_u2526__u2042_((int[])(recoveredValue1));
            if ((recoveredValue14 ? 1 : 0) == 0) {
               int recoveredValue15 = recoveredValue11 + (1);
               int recoveredValue16 = (int)(recoveredValue15);
               int recoveredValue17 = (int)(recoveredValue15);
               recoveredValue11 = recoveredValue16;
               recoveredValue12 = recoveredValue17;
               continue looprecoveredValue13;
            } else {
               int[] recoveredValue18 = com.spire.presentation.packages.sprqqb.spr_u2026_;
               com.spire.presentation.packages.sprfob.spr_u2020__u203C_((int[])(recoveredValue18), (int[])(recoveredValue9), (int[])(arg2));
               com.spire.presentation.packages.sprqqb.spr_u258D__u203C_((int[])(arg2), (int[])(recoveredValue7), (int[])(arg2));
               return ((1 & 1) != 0);
            }
         }
      }
   }

   private static void spr_u250B__u203C_(int[] arg0, int[] arg1, int[] arg2, int[] arg3) {
      com.spire.presentation.packages.sprqqb.spr_u258D__u203C_((int[])(arg1), (int[])(arg0), (int[])(arg1));
      com.spire.presentation.packages.sprqqb.spr_u253A__u203C_((int[])(arg1), (int[])(arg1));
      com.spire.presentation.packages.sprqqb.spr_u2327__u203B_((int[])(arg0), (int[])(arg3));
      com.spire.presentation.packages.sprqqb.spr_u2247__u203B_((int[])(arg2), (int[])(arg3), (int[])(arg0));
      com.spire.presentation.packages.sprqqb.spr_u258D__u203C_((int[])(arg2), (int[])(arg3), (int[])(arg2));
      int recoveredValue0 = com.spire.presentation.packages.sprrpb.spr_u233A__u203C_((int)(7), (int[])(arg2), (int)(2), (int)(0));
      com.spire.presentation.packages.sprqqb.spr_u322C__u20DD__u203B_((int)(recoveredValue0), (int[])(arg2));
      return;
   }

   private static void spr_u257F__u203C_(int[] arg0, int[] arg1, int[] arg2, int[] arg3, int[] arg4) {
      com.spire.presentation.packages.sprkjb.spr_u2242__u203B_((int[])(arg0), (int[])(arg3));
      int[] recoveredValue0 = com.spire.presentation.packages.sprkjb.spr_u2447__u203B_();
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = com.spire.presentation.packages.sprkjb.spr_u2447__u203B_();
      int[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= 7) {
            return;
         } else {
            com.spire.presentation.packages.sprkjb.spr_u2242__u203B_((int[])(arg1), (int[])(recoveredValue1));
            com.spire.presentation.packages.sprkjb.spr_u2242__u203B_((int[])(arg2), (int[])(recoveredValue3));
            int recoveredValue8 = (1 << recoveredValue5);
            int recoveredValue9 = recoveredValue8;
            int recoveredValue10 = (int)(recoveredValue9);
            looprecoveredValue11: while (true) {
               int recoveredValue12 = recoveredValue10 + (-1);
               if (recoveredValue12 < 0) {
                  int recoveredValue13 = recoveredValue5 + (1);
                  com.spire.presentation.packages.sprclb.spr_u252A__u203C_((int[])(arg0), (int[])(recoveredValue1), (int[])(recoveredValue3), (int[])(arg1), (int[])(arg2), (int[])(arg3), (int[])(arg4));
                  int recoveredValue14 = (int)(recoveredValue13);
                  int recoveredValue15 = (int)(recoveredValue13);
                  recoveredValue5 = recoveredValue14;
                  recoveredValue6 = recoveredValue15;
                  continue looprecoveredValue7;
               } else {
                  com.spire.presentation.packages.sprclb.spr_u250B__u203C_((int[])(arg1), (int[])(arg2), (int[])(arg3), (int[])(arg4));
                  int recoveredValue16 = (int)(recoveredValue12);
                  recoveredValue10 = recoveredValue16;
                  continue looprecoveredValue11;
               }
            }
         }
      }
   }

   private static void spr_u252A__u203C_(int[] arg0, int[] arg1, int[] arg2, int[] arg3, int[] arg4, int[] arg5, int[] arg6) {
      com.spire.presentation.packages.sprqqb.spr_u258D__u203C_((int[])(arg4), (int[])(arg2), (int[])(arg6));
      com.spire.presentation.packages.sprqqb.spr_u258D__u203C_((int[])(arg6), (int[])(arg0), (int[])(arg6));
      com.spire.presentation.packages.sprqqb.spr_u258D__u203C_((int[])(arg3), (int[])(arg1), (int[])(arg5));
      com.spire.presentation.packages.sprqqb.spr_u2247__u203B_((int[])(arg5), (int[])(arg6), (int[])(arg5));
      com.spire.presentation.packages.sprqqb.spr_u258D__u203C_((int[])(arg3), (int[])(arg2), (int[])(arg6));
      com.spire.presentation.packages.sprkjb.spr_u2242__u203B_((int[])(arg5), (int[])(arg3));
      com.spire.presentation.packages.sprqqb.spr_u258D__u203C_((int[])(arg4), (int[])(arg1), (int[])(arg4));
      com.spire.presentation.packages.sprqqb.spr_u2247__u203B_((int[])(arg4), (int[])(arg6), (int[])(arg4));
      com.spire.presentation.packages.sprqqb.spr_u2327__u203B_((int[])(arg4), (int[])(arg5));
      com.spire.presentation.packages.sprqqb.spr_u258D__u203C_((int[])(arg5), (int[])(arg0), (int[])(arg5));
      return;
   }
}
