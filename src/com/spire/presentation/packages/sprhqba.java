package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import java.lang.reflect.InvocationTargetException;

public class sprhqba {
   public sprdfca spr_u2018_;
   public sprecz spr_u2020_;
   public sprhfr spr_u2026_;
   public spryaca spr_u203C_;
   public sprxbca spr_u201D_;
   public sprxrba spr_u2031_;

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) throws DocumentEditException {
      sprhqba sprhqba;
      label37: {
         label36:
         if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spryaca.spr_u203B_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
            this.spr_u203C_ = new spryaca();

            try {
               this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
            } catch (InvocationTargetException invocationtargetexception) {
               sprhqba = this;
               invocationtargetexception.printStackTrace();
               break label37;
            } catch (InstantiationException instantiationexception) {
               sprhqba = this;
               instantiationexception.printStackTrace();
               break label37;
            } catch (IllegalAccessException illegalaccessexception) {
               illegalaccessexception.printStackTrace();
               break label36;
            }

            sprhqba = this;
            break label37;
         }

         sprhqba = this;
      }

      sprhqba.spr_u2026_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprdfca.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2018_ = new sprdfca();
         this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprxrba.spr_u2020_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2031_ = new sprxrba();
         this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      this.spr_u2020_ = (sprecz)sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201D_ = new sprxbca(null);
         this.spr_u201D_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, "txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 << 1;
      int k1 = (2 ^ 5) << 3 ^ 2 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 3;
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

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      if (this.spr_u2018_ != null) {
         this.spr_u2018_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2020_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2020_);
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr, "txPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2026_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2026_);
      }
   }

   public sprhqba(sprhfr sprhfr) throws DocumentEditException {
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }
}
