package com.spire.presentation.packages;

@sprtea
public class sprwmr {
   private boolean spr_u203C_;
   private boolean spr_u201D_;
   private sprlnga spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 5 << 1;
      int k1 = 2 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 3 << 1;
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

   public double spr_u2591__u2542_/* $VF was: spr░╂ */(String s, double d0) {
      String s1;
      return (s1 = this.spr_u257B__u2541_/* $VF was: spr╻╁ */(s, null)) != null ? sprebp.spr_u251B__u2521_/* $VF was: spr┛┡ */(s1) : d0;
   }

   @sprtea
   public boolean spr_u2444__u2542_/* $VF was: spr⑄╂ */(boolean i) {
      return this.spr_u2505__u2542_/* $VF was: spr┅╂ */("val", (boolean)i);
   }

   public void spr_u252F__u2542_/* $VF was: spr┯╂ */() {
      this.spr_u2031_.spr_u2042__u2542_/* $VF was: spr⁂╂ */();
      if (!this.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         String s = this.spr_u25A7__u253B_/* $VF was: spr▧┻ */();

         label23:
         while (true) {
            sprwmr sprwmr = this;

            while (!sprwmr.spr_u25A8__u2542_/* $VF was: spr▨╂ */(s)) {
               this.spr_u2031_.spr_u00A7_/* $VF was: spr§ */();
               if (this.spr_u2031_.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label23;
               }

               sprwmr = this;
               this.spr_u2031_.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
            }

            return;
         }
      }
   }

   public sprwmr(spreen spreen) {
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      this.spr_u2031_ = sprten.spr_u2447__u2505_/* $VF was: spr⑇┅ */(spreen);
      this.spr_u2031_.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */();
   }

   public String spr_u251F__u2446_/* $VF was: spr┟⑆ */() {
      return this.spr_u2031_.spr_u251F__u2446_/* $VF was: spr┟⑆ */();
   }

   public boolean spr_u25A8__u2542_/* $VF was: spr▨╂ */(String s) {
      return this.spr_u2031_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15 && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s);
   }

   public String spr_u25A7__u253B_/* $VF was: spr▧┻ */() {
      return this.spr_u2031_.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
   }

   public double spr_u258A__u2541_/* $VF was: spr▊╁ */() {
      return sprebp.spr_u251B__u2521_/* $VF was: spr┛┡ */(this.spr_u251F__u2446_/* $VF was: spr┟⑆ */());
   }

   @sprtea
   public String spr_u257A__u2541_/* $VF was: spr╺╁ */(String s) {
      return this.spr_u257B__u2541_/* $VF was: spr╻╁ */("val", s);
   }

   @sprtea
   public boolean spr_u2590__u2541_/* $VF was: spr▐╁ */() {
      return this.spr_u203C_;
   }

   public sprlnga spr_u2586__u2542_/* $VF was: spr▆╂ */() {
      return this.spr_u2031_;
   }

   public String spr_u2518__u2542_/* $VF was: spr┘╂ */(sprdu sprdu, sprfbn sprfbn) {
      String s = sprten.spr_u06E9__u2505_/* $VF was: spr۩┅ */((sprniga)this.spr_u2031_, sprdu, sprfbn);
      sprwmr sprwmr = this;

      while (
         sprwmr.spr_u2031_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 13
            || this.spr_u2031_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 3
            || this.spr_u2031_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 8
            || this.spr_u2031_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 14
      ) {
         sprwmr = this;
         this.spr_u2031_.spr_u00A7_/* $VF was: spr§ */();
      }

      return s;
   }

   public double spr_u2513__u2542_/* $VF was: spr┓╂ */() {
      return sprebp.spr_u251B__u2521_/* $VF was: spr┛┡ */(this.spr_u2540_/* $VF was: spr╀ */());
   }

   public String spr_u258D__u250F_/* $VF was: spr▍┏ */() {
      return this.spr_u2031_.spr_u258D__u250F_/* $VF was: spr▍┏ */();
   }

   public boolean spr_u2589__u2542_/* $VF was: spr▉╂ */() {
      return this.spr_u2031_.spr_u2589__u2542_/* $VF was: spr▉╂ */();
   }

   @sprtea
   public sprpdja spr_u2525__u2542_/* $VF was: spr┥╂ */() {
      sprpdja sprpdja = new sprpdja();
      sprnmga sprnmga = sprten.spr_u215A__u2504_/* $VF was: spr⅚┄ */(sprpdja, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
      sprnmga.spr_u2593__u25A8_/* $VF was: spr▓▨ */(this.spr_u2031_, false);
      sprnmga.spr_u222D__u00AE_/* $VF was: spr∭® */();
      return sprpdja;
   }

   public String spr_u25A0__u250E_/* $VF was: spr■┎ */() {
      return this.spr_u2031_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
   }

   @sprtea
   public double spr_u2557__u2542_/* $VF was: spr╗╂ */(double d0) {
      return this.spr_u2591__u2542_/* $VF was: spr░╂ */("val", d0);
   }

   public int spr_u25A1__u2542_/* $VF was: spr□╂ */() {
      return (int)(sprebp.spr_u2042__u2529_/* $VF was: spr⁂┩ */(this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */()) & 4294967295L);
   }

   public int spr_u2031__u2542_/* $VF was: spr‱╂ */() {
      return sprebp.spr_u2544__u2521_/* $VF was: spr╄┡ */(this.spr_u251F__u2446_/* $VF was: spr┟⑆ */());
   }

   public sprlzia spr_u2522__u2542_/* $VF was: spr┢╂ */(String s, sprlzia sprlzia) {
      String s1;
      return sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s1 = this.spr_u257B__u2541_/* $VF was: spr╻╁ */(s, null)) ? new sprlzia(s1) : sprlzia;
   }

   public String spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }

   public sprniga spr_u2159__u2542_/* $VF was: spr⅙╂ */() {
      return (sprniga)this.spr_u2031_;
   }

   public void spr_u232B__u2542_/* $VF was: spr⌫╂ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public sprwmr(spreen spreen, spralq spralq) {
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      this.spr_u2031_ = sprten.spr_u2155__u2505_/* $VF was: spr⅕┅ */(spreen, spralq);
      this.spr_u2031_.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */();
   }

   public boolean spr_u2327__u2542_/* $VF was: spr⌧╂ */(String s) {
      return this.spr_u2592__u2542_/* $VF was: spr▒╂ */(s, 0);
   }

   @sprtea
   public int spr_u2580__u2542_/* $VF was: spr▀╂ */(int i) {
      return this.spr_u203C__u2542_/* $VF was: spr‼╂ */("val", i);
   }

   public String spr_u2546__u2542_/* $VF was: spr╆╂ */() {
      return this.spr_u2518__u2542_/* $VF was: spr┘╂ */(null, null);
   }

   public boolean spr_u2592__u2542_/* $VF was: spr▒╂ */(String s, int i) {
      this.spr_u2031_.spr_u2042__u2542_/* $VF was: spr⁂╂ */();
      if (this.spr_u2589__u2542_/* $VF was: spr▉╂ */() && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)) {
         return false;
      }

      while (this.spr_u2031_.spr_u00A7_/* $VF was: spr§ */()) {
         switch (this.spr_u2031_.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
            case 1:

               return true;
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
               break;
            case 3:
            case 4:
               if ((i & 1) != 0) {
                  return true;
               }
               break;
            case 13:
               if ((i & 4) != 0) {
                  return true;
               }
               break;
            case 14:
               if ((i & 2) != 0) {
                  return true;
               }
               break;
            case 15:
               if (this.spr_u25A8__u2542_/* $VF was: spr▨╂ */(s)) {
                  return false;
               }
         }
      }

      return false;
   }

   public sprwmr(sprniga sprniga) {
      this.spr_u2031_ = sprniga;
      this.spr_u2031_.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */();
   }

   public boolean spr_u25A7__u2541_/* $VF was: spr▧╁ */() {
      return sprebp.spr_u2589__u2521_/* $VF was: spr▉┡ */(this.spr_u251F__u2446_/* $VF was: spr┟⑆ */());
   }

   @sprtea
   public void spr_u2528__u2542_/* $VF was: spr┨╂ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
   }

   public String spr_u2525__u2018_/* $VF was: spr┥‘ */(String s) {
      return this.spr_u2031_.spr_u2525__u2018_/* $VF was: spr┥‘ */(s);
   }

   public int spr_u254B__u2542_/* $VF was: spr╋╂ */() {
      return sprebp.spr_u2544__u2521_/* $VF was: spr╄┡ */(this.spr_u2540_/* $VF was: spr╀ */());
   }

   public boolean spr_u25A7__u2542_/* $VF was: spr▧╂ */(boolean i) {
      while (this.spr_u2031_.spr_u252D__u2542_/* $VF was: spr┭╂ */()) {
         if (!"xmlns".equals(this.spr_u2031_.spr_u258D__u250F_/* $VF was: spr▍┏ */()) || !i) {
            return true;
         }
      }

      return false;
   }

   public String spr_u257B__u2541_/* $VF was: spr╻╁ */(String s, String s1) {
      String s2 = s1;

      sprwmr sprwmr;
      while (true) {
         if (this.spr_u2031_.spr_u252D__u2542_/* $VF was: spr┭╂ */()) {
            if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)) {
               continue;
            }

            sprwmr = this;
            s2 = this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
            break;
         }

         sprwmr = this;
         break;
      }

      sprwmr.spr_u2031_.spr_u2042__u2542_/* $VF was: spr⁂╂ */();
      return s2;
   }

   public boolean spr_u2505__u2542_/* $VF was: spr┅╂ */(String s, boolean i) {
      String s1;
      return (boolean)((s1 = this.spr_u257B__u2541_/* $VF was: spr╻╁ */(s, null)) == null ? i : spr_u2046__u2542_/* $VF was: spr⁆╂ */(s1));
   }

   public int spr_u232C__u2542_/* $VF was: spr⌬╂ */(boolean i) {
      return sprebp.spr_u2327__u2529_/* $VF was: spr⌧┩ */(this.spr_u2540_/* $VF was: spr╀ */(), (boolean)i);
   }

   public String spr_u2155__u2542_/* $VF was: spr⅕╂ */() {
      return this.spr_u2031_
         .spr_u251F__u2446_/* $VF was: spr┟⑆ */()
         .replace(sprsjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("R4=|=(R"), "\r")
         .replace(sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("r*\u001db\u001d\u0016r"), "\r")
         .replace(sprsjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("R4=|=.R"), sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("&"))
         .replace(sprsjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("R4=|=\u000eR"), sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("&"));
   }

   public void spr_u224C__u2542_/* $VF was: spr≌╂ */(spreen spreen, int i, sprcip sprcip) {
      this.spr_u2031_.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */();
      if (i <= 2 && sprcip != null) {
         if (sprcip.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > i) {
            spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
            this.spr_u2031_ = sprten.spr_u2449__u2505_/* $VF was: spr⑉┅ */(spreen, sprcip);
            this.spr_u2031_.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */();
         }
      }
   }

   public boolean spr_u25A5__u2541_/* $VF was: spr▥╁ */() {
      return spr_u2046__u2542_/* $VF was: spr⁆╂ */(this.spr_u2540_/* $VF was: spr╀ */());
   }

   public static boolean spr_u2046__u2542_/* $VF was: spr⁆╂ */(String s) {
      return "1".equals(s) || "true".equals(s) || "t".equals(s);
   }

   public boolean spr_u2502__u2542_/* $VF was: spr│╂ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u252D__u2542_/* $VF was: spr┭╂ */() {
      return this.spr_u25A7__u2542_/* $VF was: spr▧╂ */(true);
   }

   public boolean spr_u2042__u2542_/* $VF was: spr⁂╂ */() {
      return this.spr_u2031_.spr_u2042__u2542_/* $VF was: spr⁂╂ */();
   }

   public sprwmr(String s, spralq spralq) {
      this.spr_u2031_ = sprten.spr_u322B__u20E1__u2504_/* $VF was: spr㈫⃡┄ */(s, spralq);
      this.spr_u2031_.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */();
   }

   public int spr_u203C__u2542_/* $VF was: spr‼╂ */(String s, int i) {
      String s1;
      return (s1 = this.spr_u257B__u2541_/* $VF was: spr╻╁ */(s, null)) != null ? sprebp.spr_u2544__u2521_/* $VF was: spr╄┡ */(s1) : i;
   }
}
