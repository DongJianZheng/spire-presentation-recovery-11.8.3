package com.spire.presentation.packages;

public class sprklr {
   private boolean spr_u222C_;
   private int spr_u2326_;
   private sprcrr spr_u2243_;
   private String spr_u2327_;
   private sprwor spr_u232B_;
   private int spr_u2339_;
   private int spr_u21A0_;
   private int spr_u233B_;
   private int spr_u224C_;
   private sprpnr spr_u232D_;
   private int spr_u222E_;
   private int spr_u232C_;
   private boolean spr_u224B_;
   private static spralq spr_uFE34_ = new spralq();
   private String spr_u2042_;
   private boolean spr_u2030_;
   private String spr_uFE3C_;
   private int[] spr_u2023_;
   private String spr_u2013_;
   private int spr_uFEFF__u2014_;
   private int spr_u00AC_;
   private int spr_uFE3B_;
   private String spr_u203B_;
   private int spr_u00A7_;
   private sprgmr spr_u2046_;
   private float spr_u2122_;
   private int spr_u2021_;
   public sprwvn spr_u2022_ ;
   private int spr_u00AE_;
   private sprgir spr_u00A9_;
   private int spr_u2019_;
   private sprijr spr_u00B6_;
   private sprwor spr_u201C_;
   private boolean spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private static spralq spr_u201D_ = new spralq();
   private int spr_u2031_;

   public String spr_u215C__u251C_/* $VF was: spr⅜├ */() {
      return this.spr_u2013_;
   }

   public float spr_u25A7__u2510_/* $VF was: spr▧┐ */() {
      return this.spr_u2122_;
   }

   public boolean spr_u2531__u2541_/* $VF was: spr┱╁ */() {
      return this.spr_u224B_;
   }

   public int spr_u2516__u2540_/* $VF was: spr┖╀ */(String s) {
      int i = 0;

      int a;
      for (int k = a = 0; k < s.length(); k = a) {
         sprnir sprnir = this.spr_u2243_.spr_u2019__u2541_/* $VF was: spr’╁ */(s.charAt(a));
         a++;
         i += sprnir.spr_u257C__u2524_/* $VF was: spr╼┤ */();
      }

      return i;
   }

   public void spr_u222E__u251D_/* $VF was: spr∮┝ */(int i) {
      this.spr_u00AE_ = i;
   }

   public sprcrr spr_u2440__u2506_/* $VF was: spr⑀┆ */() {
      return this.spr_u2243_;
   }

   public sprijr spr_u233C__u2541_/* $VF was: spr⌼╁ */() {
      return this.spr_u00B6_;
   }

   public int spr_u252F__u00AC_/* $VF was: spr┯¬ */() {
      return this.spr_uFE3B_;
   }

   public sprgmr spr_u246B__u00AE_/* $VF was: spr⑫® */() {
      return this.spr_u2046_;
   }

   public int spr_u3028__u251C_/* $VF was: spr〨├ */() {
      return this.spr_u203C_;
   }

   public void spr_u2555__u2540_/* $VF was: spr╕╀ */(sprwor sprwor) {
      this.spr_u201C_ = sprwor;
   }

   public sprpnr spr_u2526__u251C_/* $VF was: spr┦├ */() {
      return this.spr_u232D_;
   }

   public int spr_u2505__u2507_/* $VF was: spr┅┇ */() {
      return this.spr_u2026_;
   }

   public sprwor spr_u2540__u252E_/* $VF was: spr╀┮ */() {
      return this.spr_u201C_;
   }

   public int spr_u2501__u2524_/* $VF was: spr━┤ */() {
      return this.spr_u21A0_;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean spr_u2533__u2541_/* $VF was: spr┳╁ */(String s, int i, int j, int[] aint) throws Exception {
      if (i >= 2 && i <= 33) {
         String s1 = new StringBuilder().insert(0, s).append(i).append(j).toString();
         spralq spralqx = spr_u201D_;
         synchronized (spr_u201D_) {
            Object a;
            spralq spralqx__local121_20 = spralqx;
            if ((a = spr_u201D_.get(s1)) == null) {
               sprvzm sprvzm = sprzpr.spr_u2026_ == null
                  ? null
                  : sprzpr.spr_u2026_.spr_u232E__u2504_/* $VF was: spr⌮┄ */(new StringBuilder().insert(0, s).append(sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("d++;")).toString());
               if (sprvzm == null) {
                  spr_u201D_.put(s1, -1);
                  return false;
               }

               sprujo sprujo = new sprujo(sprzpr.spr_u2026_.spr_u252C__u2504_/* $VF was: spr┬┄ */(sprvzm));
               int k = 0;
               if ((j & 1) != 0) {
                  k = 32;
               }

               byte[] ax = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(64);
               aint[0] = ax[i + k - 2] & 255;
               spr_u201D_.put(new StringBuilder().insert(0, s).append(i).append(j).toString(), aint[0]);
            } else {
               if ((Integer)a == -1) {
                  return false;
               }

               aint[0] = (Integer)spr_u201D_.get(s1);
            }

            // $VF: monitorexit
            return true;
         }
      } else {
         return false;
      }
   }

   public void spr_u2327__u2506_/* $VF was: spr⌧┆ */(int i) {
      this.spr_u2026_ = i;
   }

   public void spr_u2543__u2524_/* $VF was: spr╃┤ */(boolean i) {
      this.spr_u222C_ = (boolean)i;
   }

   public void spr_u2154__u2540_/* $VF was: spr⅔╀ */(sprcrr sprcrr) {
      this.spr_u2243_ = sprcrr;
   }

   public void spr_u25A7__u251D_/* $VF was: spr▧┝ */(int i) {
      this.spr_u224C_ = i;
   }

   public void spr_u2514__u2524_/* $VF was: spr└┤ */(int i) {
      this.spr_u203C_ = i;
   }

   public void spr_u2524__u251C_/* $VF was: spr┤├ */(float f) {
      this.spr_u2122_ = f;
   }

   public void spr_u2502__u2524_/* $VF was: spr│┤ */(int i) {
      this.spr_u2031_ = i;
   }

   public sprgir spr_u2103__u2540_/* $VF was: spr℃╀ */() {
      return this.spr_u00A9_;
   }

   public int spr_u2594__u251D_/* $VF was: spr▔┝ */() {
      return this.spr_u2021_;
   }

   public void spr_u2510__u2524_/* $VF was: spr┐┤ */(int i) {
      this.spr_u2021_ = i;
   }

   public float spr_u2547__u2541_/* $VF was: spr╇╁ */(char i, float f) throws Exception {
      int j = 96;
      int a = ~((int)((f * 20.0F * j + 720.0F) / 1440.0F)) + 1;
      return this.spr_u2446__u2541_/* $VF was: spr⑆╁ */(-a, (char)i, (int)f).spr_u2020_;
   }

   public int spr_u2508__u251C_/* $VF was: spr┈├ */() {
      return this.spr_u2326_;
   }

   public void spr_u2243__u2513_/* $VF was: spr≃┓ */(int i) {
      this.spr_u2339_ = i;
   }

   public int spr_uFEFF__u2014__u2524_/* $VF was: spr﻿—┤ */() {
      return this.spr_u232C_;
   }

   public void spr_u251E__u251C_/* $VF was: spr┞├ */(int i) {
      this.spr_u00AC_ = i;
   }

   public void spr_u2507__u2524_/* $VF was: spr┇┤ */(boolean i) {
      this.spr_u2030_ = (boolean)i;
   }

   public boolean spr_u2440__u2524_/* $VF was: spr⑀┤ */() {
      return this.spr_u2018_;
   }

   public void spr_u2247__u2507_/* $VF was: spr≇┇ */(int i) {
      this.spr_u2019_ = i;
   }

   public float spr_u2557__u251C_/* $VF was: spr╗├ */(float f) {
      return this.spr_u215A__u251D_/* $VF was: spr⅚┝ */(this.spr_u2542__u00AC_/* $VF was: spr╂¬ */(), f);
   }

   public void spr_u2447__u2524_/* $VF was: spr⑇┤ */(int i) {
      this.spr_u2026_ = i;
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_uFE3B_ + this.spr_uFEFF__u2014_;
   }

   public String spr_u222B__u251D_/* $VF was: spr∫┝ */() {
      return this.spr_uFE3C_;
   }

   public void spr_u2157__u251D_/* $VF was: spr⅗┝ */(String s) {
      this.spr_u2013_ = s;
   }

   public int spr_u2527__u2524_/* $VF was: spr┧┤ */() {
      return this.spr_u00A7_;
   }

   public int spr_u2521__u2541_(java.lang.String arg0, float arg1) throws java.lang.Exception {
      int recoveredValue0 = 96;
      float recoveredValue1 = (arg1 * 20.0F);
      float recoveredValue2 = (float)(recoveredValue0);
      float recoveredValue3 = (recoveredValue1 * recoveredValue2);
      float recoveredValue4 = (recoveredValue3 + 720.0F);
      float recoveredValue5 = (recoveredValue4 / 1440.0F);
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (recoveredValue6 ^ -1);
      int recoveredValue9 = (recoveredValue8 + 1);
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 0;
      int recoveredValue12 = 0;
      int recoveredValue13 = (int)(recoveredValue11);
      int recoveredValue14 = (int)(recoveredValue12);
      int recoveredValue15 = (int)(0);
      looprecoveredValue16: while (true) {
         int recoveredValue17 = ((java.lang.String)(arg0)).length();
         if (recoveredValue15 >= recoveredValue17) {
            return (int)(recoveredValue13);
         } else {
            char recoveredValue18 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue14));
            char recoveredValue19 = recoveredValue18;
            int recoveredValue20 = -(recoveredValue10);
            int recoveredValue21 = (int)(arg1);
            com.spire.presentation.packages.sprylr recoveredValue22 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2446__u2541_((int)(recoveredValue20), (char)(recoveredValue19), (int)(recoveredValue21));
            com.spire.presentation.packages.sprylr recoveredValue23 = recoveredValue22;
            int recoveredValue24 = recoveredValue14 + (1);
            int recoveredValue25 = ((com.spire.presentation.packages.sprylr)(recoveredValue23)).spr_u2020_;
            int recoveredValue26 = (recoveredValue13 + recoveredValue25);
            int recoveredValue27 = recoveredValue26;
            int recoveredValue28 = (int)(recoveredValue27);
            int recoveredValue29 = (int)(recoveredValue24);
            int recoveredValue30 = (int)(recoveredValue24);
            recoveredValue13 = recoveredValue28;
            recoveredValue14 = recoveredValue29;
            recoveredValue15 = recoveredValue30;
            continue looprecoveredValue16;
         }
      }
   }

   public int spr_u250B__u2541_/* $VF was: spr┋╁ */(char i) {
      return this.spr_u2243_.spr_u2019__u2541_/* $VF was: spr’╁ */((char)i).spr_u2520__u2507_/* $VF was: spr┠┇ */();
   }

   public void spr_u258E__u2540_/* $VF was: spr▎╀ */(sprpnr sprpnr) {
      this.spr_u232D_ = sprpnr;
   }

   public int spr_u258F__u00AC_/* $VF was: spr▏¬ */() {
      return this.spr_uFEFF__u2014_;
   }

   public void spr_u258C__u251C_/* $VF was: spr▌├ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public void spr_u2153__u2540_/* $VF was: spr⅓╀ */(sprgmr sprgmr) {
      this.spr_u2046_ = sprgmr;
   }

   public int spr_u251D__u251C_/* $VF was: spr┝├ */() {
      return this.spr_u224C_;
   }

   public int spr_u224C__u2524_/* $VF was: spr≌┤ */() {
      return this.spr_u2026_;
   }

   public void spr_u2538__u2540_/* $VF was: spr┸╀ */(int i) {
      this.spr_u222E_ = i;
   }

   public int spr_u2544__u251C_/* $VF was: spr╄├ */() {
      return this.spr_u00AE_;
   }

   public int spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      return this.spr_u2019_;
   }

   public static com.spire.presentation.packages.sprlfja spr_u2524__u2540_(java.lang.String arg0, int arg1, java.lang.String arg2, int arg3) throws java.lang.Exception {
      int recoveredValue0 = 96;
      int recoveredValue1 = (arg1 * 20);
      int recoveredValue2 = (recoveredValue1 * recoveredValue0);
      int recoveredValue3 = (recoveredValue2 + 720);
      int recoveredValue4 = (recoveredValue3 / 1440);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue4 ^ -1);
      int recoveredValue7 = (recoveredValue6 + 1);
      int recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprklr recoveredValue9 = com.spire.presentation.packages.sprzpr.spr_u2554__u2540_((java.lang.String)(arg0), (int)(arg3), (boolean)(((0 & 1) != 0)));
      com.spire.presentation.packages.sprklr recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprlfja recoveredValue12 = new com.spire.presentation.packages.sprlfja();
      com.spire.presentation.packages.sprlfja recoveredValue13 = recoveredValue12;
      int recoveredValue14 = 0;
      int recoveredValue15 = (int)(recoveredValue14);
      int recoveredValue16 = (int)(0);
      looprecoveredValue17: while (true) {
         int recoveredValue18 = ((java.lang.String)(arg2)).length();
         if (recoveredValue16 >= recoveredValue18) {
            return (com.spire.presentation.packages.sprlfja)(recoveredValue13);
         } else {
            char recoveredValue19 = ((java.lang.String)(arg2)).charAt((int)(recoveredValue15));
            char recoveredValue20 = recoveredValue19;
            int recoveredValue21 = -(recoveredValue8);
            com.spire.presentation.packages.sprylr recoveredValue22 = ((com.spire.presentation.packages.sprklr)(recoveredValue10)).spr_u2446__u2541_((int)(recoveredValue21), (char)(recoveredValue20), (int)(arg1));
            com.spire.presentation.packages.sprylr recoveredValue23 = recoveredValue22;
            int recoveredValue24 = ((com.spire.presentation.packages.sprlfja)(recoveredValue13)).spr_u222B__u00AC_();
            int recoveredValue25 = ((com.spire.presentation.packages.sprylr)(recoveredValue23)).spr_u2020_;
            int recoveredValue26 = (recoveredValue24 + recoveredValue25);
            ((com.spire.presentation.packages.sprlfja)(recoveredValue13)).spr_u2504__u00A7_((int)(recoveredValue26));
            int recoveredValue27 = -1;
            int[] recoveredValue28 = new int[1];
            recoveredValue28[0] = recoveredValue27;
            int[] recoveredValue29 = recoveredValue28;
            boolean recoveredValue30 = ((com.spire.presentation.packages.sprklr)(recoveredValue10)).spr_u2533__u2541_((java.lang.String)(arg0), (int)(arg1), (int)(arg3), (int[])(recoveredValue29));
            boolean recoveredValue31 = recoveredValue30;
            int recoveredValue32 = recoveredValue29[0];
            int recoveredValue33 = recoveredValue32;
            if ((recoveredValue31 ? 1 : 0) == 0) {
               int recoveredValue34 = ((com.spire.presentation.packages.sprklr)(recoveredValue10)).spr_u2542__u00AC_();
               float recoveredValue35 = (float)(recoveredValue34);
               float recoveredValue36 = (float)(arg1);
               float recoveredValue37 = ((com.spire.presentation.packages.sprklr)(recoveredValue10)).spr_u215A__u251D_((float)(recoveredValue35), (float)(recoveredValue36));
               float recoveredValue38 = (recoveredValue37 * 1.333299994468689F);
               int recoveredValue39 = (int)(recoveredValue38);
               ((com.spire.presentation.packages.sprylr)(recoveredValue23)).spr_u2019_ = recoveredValue39;
               int recoveredValue40 = ((com.spire.presentation.packages.sprlfja)(recoveredValue13)).spr_u2525__uFEFF__u2014_();
               int recoveredValue41 = ((com.spire.presentation.packages.sprylr)(recoveredValue23)).spr_u2019_;
               if (recoveredValue40 >= recoveredValue41) {
                  int recoveredValue42 = recoveredValue15 + (1);
                  int recoveredValue43 = (int)(recoveredValue42);
                  int recoveredValue44 = (int)(recoveredValue42);
                  recoveredValue15 = recoveredValue43;
                  recoveredValue16 = recoveredValue44;
                  continue looprecoveredValue17;
               } else {
                  int recoveredValue45 = ((com.spire.presentation.packages.sprylr)(recoveredValue23)).spr_u2019_;
                  ((com.spire.presentation.packages.sprlfja)(recoveredValue13)).spr_u2519__u00A7_((int)(recoveredValue45));
                  int recoveredValue46 = recoveredValue15 + (1);
                  int recoveredValue47 = (int)(recoveredValue46);
                  int recoveredValue48 = (int)(recoveredValue46);
                  recoveredValue15 = recoveredValue47;
                  recoveredValue16 = recoveredValue48;
                  continue looprecoveredValue17;
               }
            } else {
               ((com.spire.presentation.packages.sprylr)(recoveredValue23)).spr_u2019_ = recoveredValue33;
               int recoveredValue49 = ((com.spire.presentation.packages.sprlfja)(recoveredValue13)).spr_u2525__uFEFF__u2014_();
               int recoveredValue50 = ((com.spire.presentation.packages.sprylr)(recoveredValue23)).spr_u2019_;
               if (recoveredValue49 >= recoveredValue50) {
                  int recoveredValue51 = recoveredValue15 + (1);
                  int recoveredValue52 = (int)(recoveredValue51);
                  int recoveredValue53 = (int)(recoveredValue51);
                  recoveredValue15 = recoveredValue52;
                  recoveredValue16 = recoveredValue53;
                  continue looprecoveredValue17;
               } else {
                  int recoveredValue54 = ((com.spire.presentation.packages.sprylr)(recoveredValue23)).spr_u2019_;
                  ((com.spire.presentation.packages.sprlfja)(recoveredValue13)).spr_u2519__u00A7_((int)(recoveredValue54));
                  int recoveredValue55 = recoveredValue15 + (1);
                  int recoveredValue56 = (int)(recoveredValue55);
                  int recoveredValue57 = (int)(recoveredValue55);
                  recoveredValue15 = recoveredValue56;
                  recoveredValue16 = recoveredValue57;
                  continue looprecoveredValue17;
               }
            }
         }
      }
   }

   public int spr_u2523__u2541_/* $VF was: spr┣╁ */() {
      return this.spr_u222E_;
   }

   public int spr_u2156__u00AE_/* $VF was: spr⅖® */() {
      return this.spr_u2339_;
   }

   public int spr_u250E__u2524_/* $VF was: spr┎┤ */() {
      return this.spr_u00AC_;
   }

   public void spr_u253E__u2540_/* $VF was: spr┾╀ */(int i) {
      this.spr_uFE3B_ = i;
   }

   public void spr_u2547__u251C_/* $VF was: spr╇├ */(int i) {
      this.spr_u233B_ = i;
   }

   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      return this.spr_u2327_;
   }

   public void spr_u253C__u2540_/* $VF was: spr┼╀ */(sprijr sprijr) {
      this.spr_u00B6_ = sprijr;
   }

   public boolean spr_u222B__u2510_/* $VF was: spr∫┐ */() {
      return this.spr_u222C_;
   }

   public void spr_u2446__u2524_/* $VF was: spr⑆┤ */(int i) {
      this.spr_u00A7_ = i;
   }

   public int spr_u2542__u00AC_/* $VF was: spr╂¬ */() {
      return this.spr_u2020_;
   }

   public com.spire.presentation.packages.sprylr spr_u2446__u2541_(int arg0, char arg1, int arg2) throws java.lang.Exception {
      com.spire.presentation.packages.sprylr recoveredValue1 = new com.spire.presentation.packages.sprylr();
      com.spire.presentation.packages.sprylr recoveredValue2 = recoveredValue1;
      int recoveredValue3 = arg0;
      int recoveredValue4 = arg0;
      if (recoveredValue3 < 65535) {
         if (recoveredValue4 < 65535) {
            int recoveredValue5 = (recoveredValue3 << 6);
            int recoveredValue6 = recoveredValue5;
            int recoveredValue7 = (recoveredValue4 << 6);
            int recoveredValue8 = recoveredValue7;
            int recoveredValue9 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2505__u2507_();
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = recoveredValue9;
            int recoveredValue12 = recoveredValue6;
            int recoveredValue13 = recoveredValue8;
            int recoveredValue14 = com.spire.presentation.packages.sprghr.spr_u2585__u2540_((int)(recoveredValue12), (int)(recoveredValue11));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2018_ = recoveredValue14;
            int recoveredValue15 = com.spire.presentation.packages.sprghr.spr_u2585__u2540_((int)(recoveredValue13), (int)(recoveredValue10));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_ = recoveredValue15;
            int recoveredValue16 = (recoveredValue12 + 32);
            int recoveredValue17 = (recoveredValue16 >> 6);
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2031_ = recoveredValue17;
            int recoveredValue18 = (recoveredValue13 + 32);
            int recoveredValue19 = (recoveredValue18 >> 6);
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u203C_ = recoveredValue19;
            int recoveredValue20 = ((com.spire.presentation.packages.sprklr)(this)).spr_u252F__u00AC_();
            int recoveredValue21 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_;
            int recoveredValue22 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue20), (int)(recoveredValue21));
            int recoveredValue23 = com.spire.presentation.packages.sprghr.spr_u2102__u2540_((int)(recoveredValue22));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue23;
            int recoveredValue24 = ((com.spire.presentation.packages.sprklr)(this)).spr_u258F__u00AC_();
            int recoveredValue25 = -(recoveredValue24);
            int recoveredValue26 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_;
            int recoveredValue27 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue25), (int)(recoveredValue26));
            int recoveredValue28 = com.spire.presentation.packages.sprghr.spr_u2122__u2541_((int)(recoveredValue27));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue28;
            int recoveredValue29 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2525__uFEFF__u2014_();
            int recoveredValue30 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_;
            int recoveredValue31 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue29), (int)(recoveredValue30));
            int recoveredValue32 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue31));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue32;
            int recoveredValue33 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2523__u2541_();
            int recoveredValue34 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2018_;
            int recoveredValue35 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue33), (int)(recoveredValue34));
            int recoveredValue36 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue35));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201C_ = recoveredValue36;
            com.spire.presentation.packages.sprwor recoveredValue37 = ((com.spire.presentation.packages.sprklr)(this)).spr_u251D__u252D_();
            com.spire.presentation.packages.sprwor recoveredValue38 = recoveredValue37;
            int recoveredValue39 = ((com.spire.presentation.packages.sprklr)(this)).spr_u250B__u2541_((char)(arg1));
            com.spire.presentation.packages.sprijr recoveredValue40 = ((com.spire.presentation.packages.sprklr)(this)).spr_u233C__u2541_();
            int recoveredValue41 = com.spire.presentation.packages.sprklr.spr_u258B__u2540_((int)(recoveredValue39), (int)(arg0), (com.spire.presentation.packages.sprijr)(recoveredValue40));
            int recoveredValue42 = recoveredValue41;
            if (recoveredValue41 <= 0) {
               com.spire.presentation.packages.sprcrr recoveredValue43 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2440__u2506_();
               com.spire.presentation.packages.sprnir recoveredValue44 = ((com.spire.presentation.packages.sprcrr)(recoveredValue43)).spr_u2019__u2541_((char)(arg1));
               int recoveredValue45 = ((com.spire.presentation.packages.sprnir)(recoveredValue44)).spr_u257C__u2524_();
               int recoveredValue46 = recoveredValue45;
               int recoveredValue47 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2018_;
               int recoveredValue48 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue45), (int)(recoveredValue47));
               int recoveredValue49 = recoveredValue48;
               int recoveredValue50 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue48));
               int recoveredValue51 = recoveredValue50;
               int recoveredValue52 = (recoveredValue50 + 63);
               int recoveredValue53 = (recoveredValue52 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue53;
               java.lang.String recoveredValue54 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2543__u250E_();
               int recoveredValue55 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2156__u00AE_();
               byte[] recoveredValue56 = this.spr_u244A__u2541_((java.lang.String)(recoveredValue54), (int)(arg2), (int)(recoveredValue55));
               byte[] recoveredValue57 = recoveredValue56;
               if (recoveredValue56 == null) {
                  int recoveredValue58 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                  int recoveredValue59 = (recoveredValue58 + 32);
                  int recoveredValue60 = (recoveredValue59 >> 6);
                  ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue60;
                  int recoveredValue61 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                  int recoveredValue62 = java.lang.Math.abs((int)(recoveredValue61));
                  int recoveredValue63 = (recoveredValue62 + 32);
                  int recoveredValue64 = (recoveredValue63 >> 6);
                  ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue64;
                  int recoveredValue65 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                  int recoveredValue66 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                  int recoveredValue67 = (recoveredValue65 + recoveredValue66);
                  int recoveredValue68 = (recoveredValue67 + 1);
                  ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue68;
                  return (com.spire.presentation.packages.sprylr)(recoveredValue2);
               } else {
                  int recoveredValue69 = recoveredValue57.length;
                  if (recoveredValue69 <= 0) {
                     int recoveredValue70 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                     int recoveredValue71 = (recoveredValue70 + 32);
                     int recoveredValue72 = (recoveredValue71 >> 6);
                     ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue72;
                     int recoveredValue73 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                     int recoveredValue74 = java.lang.Math.abs((int)(recoveredValue73));
                     int recoveredValue75 = (recoveredValue74 + 32);
                     int recoveredValue76 = (recoveredValue75 >> 6);
                     ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue76;
                     int recoveredValue77 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                     int recoveredValue78 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                     int recoveredValue79 = (recoveredValue77 + recoveredValue78);
                     int recoveredValue80 = (recoveredValue79 + 1);
                     ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue80;
                     return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                  } else {
                     if (arg1 > 127) {
                        int recoveredValue81 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                        int recoveredValue82 = (recoveredValue81 + 32);
                        int recoveredValue83 = (recoveredValue82 >> 6);
                        ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue83;
                        int recoveredValue84 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                        int recoveredValue85 = java.lang.Math.abs((int)(recoveredValue84));
                        int recoveredValue86 = (recoveredValue85 + 32);
                        int recoveredValue87 = (recoveredValue86 >> 6);
                        ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue87;
                        int recoveredValue88 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                        int recoveredValue89 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                        int recoveredValue90 = (recoveredValue88 + recoveredValue89);
                        int recoveredValue91 = (recoveredValue90 + 1);
                        ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue91;
                        return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                     } else {
                        if (arg1 < 32) {
                           int recoveredValue92 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                           int recoveredValue93 = (recoveredValue92 + 32);
                           int recoveredValue94 = (recoveredValue93 >> 6);
                           ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue94;
                           int recoveredValue95 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                           int recoveredValue96 = java.lang.Math.abs((int)(recoveredValue95));
                           int recoveredValue97 = (recoveredValue96 + 32);
                           int recoveredValue98 = (recoveredValue97 >> 6);
                           ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue98;
                           int recoveredValue99 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                           int recoveredValue100 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                           int recoveredValue101 = (recoveredValue99 + recoveredValue100);
                           int recoveredValue102 = (recoveredValue101 + 1);
                           ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue102;
                           return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                        } else {
                           int recoveredValue103 = (arg2 - 2);
                           int recoveredValue104 = (recoveredValue103 * 96);
                           int recoveredValue105 = (recoveredValue104 + arg1);
                           int recoveredValue106 = (recoveredValue105 - 32);
                           byte recoveredValue107 = recoveredValue57[recoveredValue106];
                           int recoveredValue108 = (recoveredValue107 & 255);
                           int recoveredValue109 = recoveredValue108;
                           if (recoveredValue108 <= 128) {
                              int recoveredValue110 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_;
                              int recoveredValue111 = (recoveredValue110 + recoveredValue109);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue111;
                              int recoveredValue112 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue113 = (recoveredValue112 + 32);
                              int recoveredValue114 = (recoveredValue113 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue114;
                              int recoveredValue115 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue116 = java.lang.Math.abs((int)(recoveredValue115));
                              int recoveredValue117 = (recoveredValue116 + 32);
                              int recoveredValue118 = (recoveredValue117 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue118;
                              int recoveredValue119 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue120 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue121 = (recoveredValue119 + recoveredValue120);
                              int recoveredValue122 = (recoveredValue121 + 1);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue122;
                              return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                           } else {
                              int recoveredValue123 = (recoveredValue109 - 256);
                              int recoveredValue124 = recoveredValue123;
                              int recoveredValue125 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_;
                              int recoveredValue126 = (recoveredValue125 + recoveredValue124);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue126;
                              int recoveredValue127 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue128 = (recoveredValue127 + 32);
                              int recoveredValue129 = (recoveredValue128 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue129;
                              int recoveredValue130 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue131 = java.lang.Math.abs((int)(recoveredValue130));
                              int recoveredValue132 = (recoveredValue131 + 32);
                              int recoveredValue133 = (recoveredValue132 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue133;
                              int recoveredValue134 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue135 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue136 = (recoveredValue134 + recoveredValue135);
                              int recoveredValue137 = (recoveredValue136 + 1);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue137;
                              return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue138 = (recoveredValue42 << 6);
               int recoveredValue139 = recoveredValue138;
               int recoveredValue140 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue138));
               int recoveredValue141 = recoveredValue140;
               int recoveredValue142 = (recoveredValue141 + 63);
               int recoveredValue143 = (recoveredValue142 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue143;
               int recoveredValue144 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
               int recoveredValue145 = (recoveredValue144 + 32);
               int recoveredValue146 = (recoveredValue145 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue146;
               int recoveredValue147 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
               int recoveredValue148 = java.lang.Math.abs((int)(recoveredValue147));
               int recoveredValue149 = (recoveredValue148 + 32);
               int recoveredValue150 = (recoveredValue149 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue150;
               int recoveredValue151 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
               int recoveredValue152 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
               int recoveredValue153 = (recoveredValue151 + recoveredValue152);
               int recoveredValue154 = (recoveredValue153 + 1);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue154;
               return (com.spire.presentation.packages.sprylr)(recoveredValue2);
            }
         } else {
            int recoveredValue155 = 65535;
            int recoveredValue156 = (recoveredValue3 << 6);
            int recoveredValue157 = recoveredValue156;
            int recoveredValue158 = (recoveredValue155 << 6);
            int recoveredValue159 = recoveredValue158;
            int recoveredValue160 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2505__u2507_();
            int recoveredValue161 = recoveredValue160;
            int recoveredValue162 = recoveredValue160;
            int recoveredValue163 = recoveredValue157;
            int recoveredValue164 = recoveredValue159;
            int recoveredValue165 = com.spire.presentation.packages.sprghr.spr_u2585__u2540_((int)(recoveredValue163), (int)(recoveredValue162));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2018_ = recoveredValue165;
            int recoveredValue166 = com.spire.presentation.packages.sprghr.spr_u2585__u2540_((int)(recoveredValue164), (int)(recoveredValue161));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_ = recoveredValue166;
            int recoveredValue167 = (recoveredValue163 + 32);
            int recoveredValue168 = (recoveredValue167 >> 6);
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2031_ = recoveredValue168;
            int recoveredValue169 = (recoveredValue164 + 32);
            int recoveredValue170 = (recoveredValue169 >> 6);
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u203C_ = recoveredValue170;
            int recoveredValue171 = ((com.spire.presentation.packages.sprklr)(this)).spr_u252F__u00AC_();
            int recoveredValue172 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_;
            int recoveredValue173 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue171), (int)(recoveredValue172));
            int recoveredValue174 = com.spire.presentation.packages.sprghr.spr_u2102__u2540_((int)(recoveredValue173));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue174;
            int recoveredValue175 = ((com.spire.presentation.packages.sprklr)(this)).spr_u258F__u00AC_();
            int recoveredValue176 = -(recoveredValue175);
            int recoveredValue177 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_;
            int recoveredValue178 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue176), (int)(recoveredValue177));
            int recoveredValue179 = com.spire.presentation.packages.sprghr.spr_u2122__u2541_((int)(recoveredValue178));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue179;
            int recoveredValue180 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2525__uFEFF__u2014_();
            int recoveredValue181 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_;
            int recoveredValue182 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue180), (int)(recoveredValue181));
            int recoveredValue183 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue182));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue183;
            int recoveredValue184 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2523__u2541_();
            int recoveredValue185 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2018_;
            int recoveredValue186 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue184), (int)(recoveredValue185));
            int recoveredValue187 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue186));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201C_ = recoveredValue187;
            com.spire.presentation.packages.sprwor recoveredValue188 = ((com.spire.presentation.packages.sprklr)(this)).spr_u251D__u252D_();
            com.spire.presentation.packages.sprwor recoveredValue189 = recoveredValue188;
            int recoveredValue190 = ((com.spire.presentation.packages.sprklr)(this)).spr_u250B__u2541_((char)(arg1));
            com.spire.presentation.packages.sprijr recoveredValue191 = ((com.spire.presentation.packages.sprklr)(this)).spr_u233C__u2541_();
            int recoveredValue192 = com.spire.presentation.packages.sprklr.spr_u258B__u2540_((int)(recoveredValue190), (int)(arg0), (com.spire.presentation.packages.sprijr)(recoveredValue191));
            int recoveredValue193 = recoveredValue192;
            if (recoveredValue192 <= 0) {
               com.spire.presentation.packages.sprcrr recoveredValue194 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2440__u2506_();
               com.spire.presentation.packages.sprnir recoveredValue195 = ((com.spire.presentation.packages.sprcrr)(recoveredValue194)).spr_u2019__u2541_((char)(arg1));
               int recoveredValue196 = ((com.spire.presentation.packages.sprnir)(recoveredValue195)).spr_u257C__u2524_();
               int recoveredValue197 = recoveredValue196;
               int recoveredValue198 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2018_;
               int recoveredValue199 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue196), (int)(recoveredValue198));
               int recoveredValue200 = recoveredValue199;
               int recoveredValue201 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue199));
               int recoveredValue202 = recoveredValue201;
               int recoveredValue203 = (recoveredValue201 + 63);
               int recoveredValue204 = (recoveredValue203 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue204;
               java.lang.String recoveredValue205 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2543__u250E_();
               int recoveredValue206 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2156__u00AE_();
               byte[] recoveredValue207 = this.spr_u244A__u2541_((java.lang.String)(recoveredValue205), (int)(arg2), (int)(recoveredValue206));
               byte[] recoveredValue208 = recoveredValue207;
               if (recoveredValue207 == null) {
                  int recoveredValue209 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                  int recoveredValue210 = (recoveredValue209 + 32);
                  int recoveredValue211 = (recoveredValue210 >> 6);
                  ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue211;
                  int recoveredValue212 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                  int recoveredValue213 = java.lang.Math.abs((int)(recoveredValue212));
                  int recoveredValue214 = (recoveredValue213 + 32);
                  int recoveredValue215 = (recoveredValue214 >> 6);
                  ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue215;
                  int recoveredValue216 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                  int recoveredValue217 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                  int recoveredValue218 = (recoveredValue216 + recoveredValue217);
                  int recoveredValue219 = (recoveredValue218 + 1);
                  ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue219;
                  return (com.spire.presentation.packages.sprylr)(recoveredValue2);
               } else {
                  int recoveredValue220 = recoveredValue208.length;
                  if (recoveredValue220 <= 0) {
                     int recoveredValue221 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                     int recoveredValue222 = (recoveredValue221 + 32);
                     int recoveredValue223 = (recoveredValue222 >> 6);
                     ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue223;
                     int recoveredValue224 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                     int recoveredValue225 = java.lang.Math.abs((int)(recoveredValue224));
                     int recoveredValue226 = (recoveredValue225 + 32);
                     int recoveredValue227 = (recoveredValue226 >> 6);
                     ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue227;
                     int recoveredValue228 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                     int recoveredValue229 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                     int recoveredValue230 = (recoveredValue228 + recoveredValue229);
                     int recoveredValue231 = (recoveredValue230 + 1);
                     ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue231;
                     return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                  } else {
                     if (arg1 > 127) {
                        int recoveredValue232 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                        int recoveredValue233 = (recoveredValue232 + 32);
                        int recoveredValue234 = (recoveredValue233 >> 6);
                        ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue234;
                        int recoveredValue235 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                        int recoveredValue236 = java.lang.Math.abs((int)(recoveredValue235));
                        int recoveredValue237 = (recoveredValue236 + 32);
                        int recoveredValue238 = (recoveredValue237 >> 6);
                        ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue238;
                        int recoveredValue239 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                        int recoveredValue240 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                        int recoveredValue241 = (recoveredValue239 + recoveredValue240);
                        int recoveredValue242 = (recoveredValue241 + 1);
                        ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue242;
                        return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                     } else {
                        if (arg1 < 32) {
                           int recoveredValue243 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                           int recoveredValue244 = (recoveredValue243 + 32);
                           int recoveredValue245 = (recoveredValue244 >> 6);
                           ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue245;
                           int recoveredValue246 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                           int recoveredValue247 = java.lang.Math.abs((int)(recoveredValue246));
                           int recoveredValue248 = (recoveredValue247 + 32);
                           int recoveredValue249 = (recoveredValue248 >> 6);
                           ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue249;
                           int recoveredValue250 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                           int recoveredValue251 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                           int recoveredValue252 = (recoveredValue250 + recoveredValue251);
                           int recoveredValue253 = (recoveredValue252 + 1);
                           ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue253;
                           return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                        } else {
                           int recoveredValue254 = (arg2 - 2);
                           int recoveredValue255 = (recoveredValue254 * 96);
                           int recoveredValue256 = (recoveredValue255 + arg1);
                           int recoveredValue257 = (recoveredValue256 - 32);
                           byte recoveredValue258 = recoveredValue208[recoveredValue257];
                           int recoveredValue259 = (recoveredValue258 & 255);
                           int recoveredValue260 = recoveredValue259;
                           if (recoveredValue259 <= 128) {
                              int recoveredValue261 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_;
                              int recoveredValue262 = (recoveredValue261 + recoveredValue260);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue262;
                              int recoveredValue263 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue264 = (recoveredValue263 + 32);
                              int recoveredValue265 = (recoveredValue264 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue265;
                              int recoveredValue266 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue267 = java.lang.Math.abs((int)(recoveredValue266));
                              int recoveredValue268 = (recoveredValue267 + 32);
                              int recoveredValue269 = (recoveredValue268 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue269;
                              int recoveredValue270 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue271 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue272 = (recoveredValue270 + recoveredValue271);
                              int recoveredValue273 = (recoveredValue272 + 1);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue273;
                              return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                           } else {
                              int recoveredValue274 = (recoveredValue260 - 256);
                              int recoveredValue275 = recoveredValue274;
                              int recoveredValue276 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_;
                              int recoveredValue277 = (recoveredValue276 + recoveredValue275);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue277;
                              int recoveredValue278 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue279 = (recoveredValue278 + 32);
                              int recoveredValue280 = (recoveredValue279 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue280;
                              int recoveredValue281 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue282 = java.lang.Math.abs((int)(recoveredValue281));
                              int recoveredValue283 = (recoveredValue282 + 32);
                              int recoveredValue284 = (recoveredValue283 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue284;
                              int recoveredValue285 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue286 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue287 = (recoveredValue285 + recoveredValue286);
                              int recoveredValue288 = (recoveredValue287 + 1);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue288;
                              return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue289 = (recoveredValue193 << 6);
               int recoveredValue290 = recoveredValue289;
               int recoveredValue291 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue289));
               int recoveredValue292 = recoveredValue291;
               int recoveredValue293 = (recoveredValue292 + 63);
               int recoveredValue294 = (recoveredValue293 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue294;
               int recoveredValue295 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
               int recoveredValue296 = (recoveredValue295 + 32);
               int recoveredValue297 = (recoveredValue296 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue297;
               int recoveredValue298 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
               int recoveredValue299 = java.lang.Math.abs((int)(recoveredValue298));
               int recoveredValue300 = (recoveredValue299 + 32);
               int recoveredValue301 = (recoveredValue300 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue301;
               int recoveredValue302 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
               int recoveredValue303 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
               int recoveredValue304 = (recoveredValue302 + recoveredValue303);
               int recoveredValue305 = (recoveredValue304 + 1);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue305;
               return (com.spire.presentation.packages.sprylr)(recoveredValue2);
            }
         }
      } else {
         int recoveredValue306 = 65535;
         if (recoveredValue4 < 65535) {
            int recoveredValue307 = (recoveredValue306 << 6);
            int recoveredValue308 = recoveredValue307;
            int recoveredValue309 = (recoveredValue4 << 6);
            int recoveredValue310 = recoveredValue309;
            int recoveredValue311 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2505__u2507_();
            int recoveredValue312 = recoveredValue311;
            int recoveredValue313 = recoveredValue311;
            int recoveredValue314 = recoveredValue308;
            int recoveredValue315 = recoveredValue310;
            int recoveredValue316 = com.spire.presentation.packages.sprghr.spr_u2585__u2540_((int)(recoveredValue314), (int)(recoveredValue313));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2018_ = recoveredValue316;
            int recoveredValue317 = com.spire.presentation.packages.sprghr.spr_u2585__u2540_((int)(recoveredValue315), (int)(recoveredValue312));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_ = recoveredValue317;
            int recoveredValue318 = (recoveredValue314 + 32);
            int recoveredValue319 = (recoveredValue318 >> 6);
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2031_ = recoveredValue319;
            int recoveredValue320 = (recoveredValue315 + 32);
            int recoveredValue321 = (recoveredValue320 >> 6);
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u203C_ = recoveredValue321;
            int recoveredValue322 = ((com.spire.presentation.packages.sprklr)(this)).spr_u252F__u00AC_();
            int recoveredValue323 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_;
            int recoveredValue324 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue322), (int)(recoveredValue323));
            int recoveredValue325 = com.spire.presentation.packages.sprghr.spr_u2102__u2540_((int)(recoveredValue324));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue325;
            int recoveredValue326 = ((com.spire.presentation.packages.sprklr)(this)).spr_u258F__u00AC_();
            int recoveredValue327 = -(recoveredValue326);
            int recoveredValue328 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_;
            int recoveredValue329 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue327), (int)(recoveredValue328));
            int recoveredValue330 = com.spire.presentation.packages.sprghr.spr_u2122__u2541_((int)(recoveredValue329));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue330;
            int recoveredValue331 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2525__uFEFF__u2014_();
            int recoveredValue332 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_;
            int recoveredValue333 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue331), (int)(recoveredValue332));
            int recoveredValue334 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue333));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue334;
            int recoveredValue335 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2523__u2541_();
            int recoveredValue336 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2018_;
            int recoveredValue337 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue335), (int)(recoveredValue336));
            int recoveredValue338 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue337));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201C_ = recoveredValue338;
            com.spire.presentation.packages.sprwor recoveredValue339 = ((com.spire.presentation.packages.sprklr)(this)).spr_u251D__u252D_();
            com.spire.presentation.packages.sprwor recoveredValue340 = recoveredValue339;
            int recoveredValue341 = ((com.spire.presentation.packages.sprklr)(this)).spr_u250B__u2541_((char)(arg1));
            com.spire.presentation.packages.sprijr recoveredValue342 = ((com.spire.presentation.packages.sprklr)(this)).spr_u233C__u2541_();
            int recoveredValue343 = com.spire.presentation.packages.sprklr.spr_u258B__u2540_((int)(recoveredValue341), (int)(arg0), (com.spire.presentation.packages.sprijr)(recoveredValue342));
            int recoveredValue344 = recoveredValue343;
            if (recoveredValue343 <= 0) {
               com.spire.presentation.packages.sprcrr recoveredValue345 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2440__u2506_();
               com.spire.presentation.packages.sprnir recoveredValue346 = ((com.spire.presentation.packages.sprcrr)(recoveredValue345)).spr_u2019__u2541_((char)(arg1));
               int recoveredValue347 = ((com.spire.presentation.packages.sprnir)(recoveredValue346)).spr_u257C__u2524_();
               int recoveredValue348 = recoveredValue347;
               int recoveredValue349 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2018_;
               int recoveredValue350 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue347), (int)(recoveredValue349));
               int recoveredValue351 = recoveredValue350;
               int recoveredValue352 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue350));
               int recoveredValue353 = recoveredValue352;
               int recoveredValue354 = (recoveredValue352 + 63);
               int recoveredValue355 = (recoveredValue354 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue355;
               java.lang.String recoveredValue356 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2543__u250E_();
               int recoveredValue357 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2156__u00AE_();
               byte[] recoveredValue358 = this.spr_u244A__u2541_((java.lang.String)(recoveredValue356), (int)(arg2), (int)(recoveredValue357));
               byte[] recoveredValue359 = recoveredValue358;
               if (recoveredValue358 == null) {
                  int recoveredValue360 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                  int recoveredValue361 = (recoveredValue360 + 32);
                  int recoveredValue362 = (recoveredValue361 >> 6);
                  ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue362;
                  int recoveredValue363 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                  int recoveredValue364 = java.lang.Math.abs((int)(recoveredValue363));
                  int recoveredValue365 = (recoveredValue364 + 32);
                  int recoveredValue366 = (recoveredValue365 >> 6);
                  ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue366;
                  int recoveredValue367 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                  int recoveredValue368 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                  int recoveredValue369 = (recoveredValue367 + recoveredValue368);
                  int recoveredValue370 = (recoveredValue369 + 1);
                  ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue370;
                  return (com.spire.presentation.packages.sprylr)(recoveredValue2);
               } else {
                  int recoveredValue371 = recoveredValue359.length;
                  if (recoveredValue371 <= 0) {
                     int recoveredValue372 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                     int recoveredValue373 = (recoveredValue372 + 32);
                     int recoveredValue374 = (recoveredValue373 >> 6);
                     ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue374;
                     int recoveredValue375 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                     int recoveredValue376 = java.lang.Math.abs((int)(recoveredValue375));
                     int recoveredValue377 = (recoveredValue376 + 32);
                     int recoveredValue378 = (recoveredValue377 >> 6);
                     ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue378;
                     int recoveredValue379 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                     int recoveredValue380 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                     int recoveredValue381 = (recoveredValue379 + recoveredValue380);
                     int recoveredValue382 = (recoveredValue381 + 1);
                     ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue382;
                     return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                  } else {
                     if (arg1 > 127) {
                        int recoveredValue383 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                        int recoveredValue384 = (recoveredValue383 + 32);
                        int recoveredValue385 = (recoveredValue384 >> 6);
                        ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue385;
                        int recoveredValue386 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                        int recoveredValue387 = java.lang.Math.abs((int)(recoveredValue386));
                        int recoveredValue388 = (recoveredValue387 + 32);
                        int recoveredValue389 = (recoveredValue388 >> 6);
                        ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue389;
                        int recoveredValue390 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                        int recoveredValue391 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                        int recoveredValue392 = (recoveredValue390 + recoveredValue391);
                        int recoveredValue393 = (recoveredValue392 + 1);
                        ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue393;
                        return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                     } else {
                        if (arg1 < 32) {
                           int recoveredValue394 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                           int recoveredValue395 = (recoveredValue394 + 32);
                           int recoveredValue396 = (recoveredValue395 >> 6);
                           ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue396;
                           int recoveredValue397 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                           int recoveredValue398 = java.lang.Math.abs((int)(recoveredValue397));
                           int recoveredValue399 = (recoveredValue398 + 32);
                           int recoveredValue400 = (recoveredValue399 >> 6);
                           ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue400;
                           int recoveredValue401 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                           int recoveredValue402 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                           int recoveredValue403 = (recoveredValue401 + recoveredValue402);
                           int recoveredValue404 = (recoveredValue403 + 1);
                           ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue404;
                           return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                        } else {
                           int recoveredValue405 = (arg2 - 2);
                           int recoveredValue406 = (recoveredValue405 * 96);
                           int recoveredValue407 = (recoveredValue406 + arg1);
                           int recoveredValue408 = (recoveredValue407 - 32);
                           byte recoveredValue409 = recoveredValue359[recoveredValue408];
                           int recoveredValue410 = (recoveredValue409 & 255);
                           int recoveredValue411 = recoveredValue410;
                           if (recoveredValue410 <= 128) {
                              int recoveredValue412 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_;
                              int recoveredValue413 = (recoveredValue412 + recoveredValue411);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue413;
                              int recoveredValue414 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue415 = (recoveredValue414 + 32);
                              int recoveredValue416 = (recoveredValue415 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue416;
                              int recoveredValue417 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue418 = java.lang.Math.abs((int)(recoveredValue417));
                              int recoveredValue419 = (recoveredValue418 + 32);
                              int recoveredValue420 = (recoveredValue419 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue420;
                              int recoveredValue421 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue422 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue423 = (recoveredValue421 + recoveredValue422);
                              int recoveredValue424 = (recoveredValue423 + 1);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue424;
                              return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                           } else {
                              int recoveredValue425 = (recoveredValue411 - 256);
                              int recoveredValue426 = recoveredValue425;
                              int recoveredValue427 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_;
                              int recoveredValue428 = (recoveredValue427 + recoveredValue426);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue428;
                              int recoveredValue429 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue430 = (recoveredValue429 + 32);
                              int recoveredValue431 = (recoveredValue430 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue431;
                              int recoveredValue432 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue433 = java.lang.Math.abs((int)(recoveredValue432));
                              int recoveredValue434 = (recoveredValue433 + 32);
                              int recoveredValue435 = (recoveredValue434 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue435;
                              int recoveredValue436 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue437 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue438 = (recoveredValue436 + recoveredValue437);
                              int recoveredValue439 = (recoveredValue438 + 1);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue439;
                              return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue440 = (recoveredValue344 << 6);
               int recoveredValue441 = recoveredValue440;
               int recoveredValue442 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue440));
               int recoveredValue443 = recoveredValue442;
               int recoveredValue444 = (recoveredValue443 + 63);
               int recoveredValue445 = (recoveredValue444 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue445;
               int recoveredValue446 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
               int recoveredValue447 = (recoveredValue446 + 32);
               int recoveredValue448 = (recoveredValue447 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue448;
               int recoveredValue449 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
               int recoveredValue450 = java.lang.Math.abs((int)(recoveredValue449));
               int recoveredValue451 = (recoveredValue450 + 32);
               int recoveredValue452 = (recoveredValue451 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue452;
               int recoveredValue453 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
               int recoveredValue454 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
               int recoveredValue455 = (recoveredValue453 + recoveredValue454);
               int recoveredValue456 = (recoveredValue455 + 1);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue456;
               return (com.spire.presentation.packages.sprylr)(recoveredValue2);
            }
         } else {
            int recoveredValue457 = 65535;
            int recoveredValue458 = (recoveredValue306 << 6);
            int recoveredValue459 = recoveredValue458;
            int recoveredValue460 = (recoveredValue457 << 6);
            int recoveredValue461 = recoveredValue460;
            int recoveredValue462 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2505__u2507_();
            int recoveredValue463 = recoveredValue462;
            int recoveredValue464 = recoveredValue462;
            int recoveredValue465 = recoveredValue459;
            int recoveredValue466 = recoveredValue461;
            int recoveredValue467 = com.spire.presentation.packages.sprghr.spr_u2585__u2540_((int)(recoveredValue465), (int)(recoveredValue464));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2018_ = recoveredValue467;
            int recoveredValue468 = com.spire.presentation.packages.sprghr.spr_u2585__u2540_((int)(recoveredValue466), (int)(recoveredValue463));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_ = recoveredValue468;
            int recoveredValue469 = (recoveredValue465 + 32);
            int recoveredValue470 = (recoveredValue469 >> 6);
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2031_ = recoveredValue470;
            int recoveredValue471 = (recoveredValue466 + 32);
            int recoveredValue472 = (recoveredValue471 >> 6);
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u203C_ = recoveredValue472;
            int recoveredValue473 = ((com.spire.presentation.packages.sprklr)(this)).spr_u252F__u00AC_();
            int recoveredValue474 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_;
            int recoveredValue475 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue473), (int)(recoveredValue474));
            int recoveredValue476 = com.spire.presentation.packages.sprghr.spr_u2102__u2540_((int)(recoveredValue475));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue476;
            int recoveredValue477 = ((com.spire.presentation.packages.sprklr)(this)).spr_u258F__u00AC_();
            int recoveredValue478 = -(recoveredValue477);
            int recoveredValue479 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_;
            int recoveredValue480 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue478), (int)(recoveredValue479));
            int recoveredValue481 = com.spire.presentation.packages.sprghr.spr_u2122__u2541_((int)(recoveredValue480));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue481;
            int recoveredValue482 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2525__uFEFF__u2014_();
            int recoveredValue483 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u00B6_;
            int recoveredValue484 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue482), (int)(recoveredValue483));
            int recoveredValue485 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue484));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue485;
            int recoveredValue486 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2523__u2541_();
            int recoveredValue487 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2018_;
            int recoveredValue488 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue486), (int)(recoveredValue487));
            int recoveredValue489 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue488));
            ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201C_ = recoveredValue489;
            com.spire.presentation.packages.sprwor recoveredValue490 = ((com.spire.presentation.packages.sprklr)(this)).spr_u251D__u252D_();
            com.spire.presentation.packages.sprwor recoveredValue491 = recoveredValue490;
            int recoveredValue492 = ((com.spire.presentation.packages.sprklr)(this)).spr_u250B__u2541_((char)(arg1));
            com.spire.presentation.packages.sprijr recoveredValue493 = ((com.spire.presentation.packages.sprklr)(this)).spr_u233C__u2541_();
            int recoveredValue494 = com.spire.presentation.packages.sprklr.spr_u258B__u2540_((int)(recoveredValue492), (int)(arg0), (com.spire.presentation.packages.sprijr)(recoveredValue493));
            int recoveredValue495 = recoveredValue494;
            if (recoveredValue494 <= 0) {
               com.spire.presentation.packages.sprcrr recoveredValue496 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2440__u2506_();
               com.spire.presentation.packages.sprnir recoveredValue497 = ((com.spire.presentation.packages.sprcrr)(recoveredValue496)).spr_u2019__u2541_((char)(arg1));
               int recoveredValue498 = ((com.spire.presentation.packages.sprnir)(recoveredValue497)).spr_u257C__u2524_();
               int recoveredValue499 = recoveredValue498;
               int recoveredValue500 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2018_;
               int recoveredValue501 = com.spire.presentation.packages.sprghr.spr_u2440__u2541_((int)(recoveredValue498), (int)(recoveredValue500));
               int recoveredValue502 = recoveredValue501;
               int recoveredValue503 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue501));
               int recoveredValue504 = recoveredValue503;
               int recoveredValue505 = (recoveredValue503 + 63);
               int recoveredValue506 = (recoveredValue505 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue506;
               java.lang.String recoveredValue507 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2543__u250E_();
               int recoveredValue508 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2156__u00AE_();
               byte[] recoveredValue509 = this.spr_u244A__u2541_((java.lang.String)(recoveredValue507), (int)(arg2), (int)(recoveredValue508));
               byte[] recoveredValue510 = recoveredValue509;
               if (recoveredValue509 == null) {
                  int recoveredValue511 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                  int recoveredValue512 = (recoveredValue511 + 32);
                  int recoveredValue513 = (recoveredValue512 >> 6);
                  ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue513;
                  int recoveredValue514 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                  int recoveredValue515 = java.lang.Math.abs((int)(recoveredValue514));
                  int recoveredValue516 = (recoveredValue515 + 32);
                  int recoveredValue517 = (recoveredValue516 >> 6);
                  ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue517;
                  int recoveredValue518 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                  int recoveredValue519 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                  int recoveredValue520 = (recoveredValue518 + recoveredValue519);
                  int recoveredValue521 = (recoveredValue520 + 1);
                  ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue521;
                  return (com.spire.presentation.packages.sprylr)(recoveredValue2);
               } else {
                  int recoveredValue522 = recoveredValue510.length;
                  if (recoveredValue522 <= 0) {
                     int recoveredValue523 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                     int recoveredValue524 = (recoveredValue523 + 32);
                     int recoveredValue525 = (recoveredValue524 >> 6);
                     ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue525;
                     int recoveredValue526 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                     int recoveredValue527 = java.lang.Math.abs((int)(recoveredValue526));
                     int recoveredValue528 = (recoveredValue527 + 32);
                     int recoveredValue529 = (recoveredValue528 >> 6);
                     ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue529;
                     int recoveredValue530 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                     int recoveredValue531 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                     int recoveredValue532 = (recoveredValue530 + recoveredValue531);
                     int recoveredValue533 = (recoveredValue532 + 1);
                     ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue533;
                     return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                  } else {
                     if (arg1 > 127) {
                        int recoveredValue534 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                        int recoveredValue535 = (recoveredValue534 + 32);
                        int recoveredValue536 = (recoveredValue535 >> 6);
                        ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue536;
                        int recoveredValue537 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                        int recoveredValue538 = java.lang.Math.abs((int)(recoveredValue537));
                        int recoveredValue539 = (recoveredValue538 + 32);
                        int recoveredValue540 = (recoveredValue539 >> 6);
                        ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue540;
                        int recoveredValue541 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                        int recoveredValue542 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                        int recoveredValue543 = (recoveredValue541 + recoveredValue542);
                        int recoveredValue544 = (recoveredValue543 + 1);
                        ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue544;
                        return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                     } else {
                        if (arg1 < 32) {
                           int recoveredValue545 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                           int recoveredValue546 = (recoveredValue545 + 32);
                           int recoveredValue547 = (recoveredValue546 >> 6);
                           ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue547;
                           int recoveredValue548 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                           int recoveredValue549 = java.lang.Math.abs((int)(recoveredValue548));
                           int recoveredValue550 = (recoveredValue549 + 32);
                           int recoveredValue551 = (recoveredValue550 >> 6);
                           ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue551;
                           int recoveredValue552 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                           int recoveredValue553 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                           int recoveredValue554 = (recoveredValue552 + recoveredValue553);
                           int recoveredValue555 = (recoveredValue554 + 1);
                           ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue555;
                           return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                        } else {
                           int recoveredValue556 = (arg2 - 2);
                           int recoveredValue557 = (recoveredValue556 * 96);
                           int recoveredValue558 = (recoveredValue557 + arg1);
                           int recoveredValue559 = (recoveredValue558 - 32);
                           byte recoveredValue560 = recoveredValue510[recoveredValue559];
                           int recoveredValue561 = (recoveredValue560 & 255);
                           int recoveredValue562 = recoveredValue561;
                           if (recoveredValue561 <= 128) {
                              int recoveredValue563 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_;
                              int recoveredValue564 = (recoveredValue563 + recoveredValue562);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue564;
                              int recoveredValue565 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue566 = (recoveredValue565 + 32);
                              int recoveredValue567 = (recoveredValue566 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue567;
                              int recoveredValue568 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue569 = java.lang.Math.abs((int)(recoveredValue568));
                              int recoveredValue570 = (recoveredValue569 + 32);
                              int recoveredValue571 = (recoveredValue570 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue571;
                              int recoveredValue572 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue573 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue574 = (recoveredValue572 + recoveredValue573);
                              int recoveredValue575 = (recoveredValue574 + 1);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue575;
                              return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                           } else {
                              int recoveredValue576 = (recoveredValue562 - 256);
                              int recoveredValue577 = recoveredValue576;
                              int recoveredValue578 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_;
                              int recoveredValue579 = (recoveredValue578 + recoveredValue577);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue579;
                              int recoveredValue580 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue581 = (recoveredValue580 + 32);
                              int recoveredValue582 = (recoveredValue581 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue582;
                              int recoveredValue583 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue584 = java.lang.Math.abs((int)(recoveredValue583));
                              int recoveredValue585 = (recoveredValue584 + 32);
                              int recoveredValue586 = (recoveredValue585 >> 6);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue586;
                              int recoveredValue587 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
                              int recoveredValue588 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
                              int recoveredValue589 = (recoveredValue587 + recoveredValue588);
                              int recoveredValue590 = (recoveredValue589 + 1);
                              ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue590;
                              return (com.spire.presentation.packages.sprylr)(recoveredValue2);
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue591 = (recoveredValue495 << 6);
               int recoveredValue592 = recoveredValue591;
               int recoveredValue593 = com.spire.presentation.packages.sprghr.spr_u2328__u2541_((int)(recoveredValue591));
               int recoveredValue594 = recoveredValue593;
               int recoveredValue595 = (recoveredValue594 + 63);
               int recoveredValue596 = (recoveredValue595 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2020_ = recoveredValue596;
               int recoveredValue597 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
               int recoveredValue598 = (recoveredValue597 + 32);
               int recoveredValue599 = (recoveredValue598 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_ = recoveredValue599;
               int recoveredValue600 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
               int recoveredValue601 = java.lang.Math.abs((int)(recoveredValue600));
               int recoveredValue602 = (recoveredValue601 + 32);
               int recoveredValue603 = (recoveredValue602 >> 6);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_ = recoveredValue603;
               int recoveredValue604 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2026_;
               int recoveredValue605 = ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u201D_;
               int recoveredValue606 = (recoveredValue604 + recoveredValue605);
               int recoveredValue607 = (recoveredValue606 + 1);
               ((com.spire.presentation.packages.sprylr)(recoveredValue2)).spr_u2019_ = recoveredValue607;
               return (com.spire.presentation.packages.sprylr)(recoveredValue2);
            }
         }
      }
   }

   public String spr_u3020__u251C_/* $VF was: spr〠├ */() {
      return this.spr_u2042_;
   }

   public void spr_u201C__u250E_/* $VF was: spr“┎ */(String s) {
      this.spr_u203B_ = s;
   }

   public String spr_u2543__u250E_/* $VF was: spr╃┎ */() {
      return this.spr_u203B_;
   }

   public void spr_u2522__u2540_/* $VF was: spr┢╀ */(String s) {
      this.spr_uFE3C_ = s;
   }

   public void spr_u2517__u2540_/* $VF was: spr┗╀ */(sprgir sprgir) {
      this.spr_u00A9_ = sprgir;
   }

   public float spr_u25A0__u2540_/* $VF was: spr■╀ */(char i, float f) {
      return this.spr_u2243_.spr_u2019__u2541_/* $VF was: spr’╁ */((char)i).spr_u257C__u2524_/* $VF was: spr╼┤ */() * f / this.spr_u2505__u2507_/* $VF was: spr┅┇ */() * 1.3334F;
   }

   public float spr_u2579__u2540_(java.lang.String arg0, float arg1) throws java.lang.Exception {
      int recoveredValue0 = 96;
      float recoveredValue1 = (arg1 * 20.0F);
      float recoveredValue2 = (float)(recoveredValue0);
      float recoveredValue3 = (recoveredValue1 * recoveredValue2);
      float recoveredValue4 = (recoveredValue3 + 720.0F);
      float recoveredValue5 = (recoveredValue4 / 1440.0F);
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (recoveredValue6 ^ -1);
      int recoveredValue9 = (recoveredValue8 + 1);
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 0;
      int recoveredValue12 = 0;
      int recoveredValue13 = (int)(recoveredValue11);
      int recoveredValue14 = (int)(recoveredValue12);
      int recoveredValue15 = (int)(0);
      looprecoveredValue16: while (true) {
         int recoveredValue17 = ((java.lang.String)(arg0)).length();
         if (recoveredValue15 >= recoveredValue17) {
            float recoveredValue18 = (float)(recoveredValue13);
            float recoveredValue19 = (recoveredValue18 / 1.333299994468689F);
            return (float)(recoveredValue19);
         } else {
            char recoveredValue20 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue14));
            char recoveredValue21 = recoveredValue20;
            int recoveredValue22 = -(recoveredValue10);
            int recoveredValue23 = (int)(arg1);
            com.spire.presentation.packages.sprylr recoveredValue24 = ((com.spire.presentation.packages.sprklr)(this)).spr_u2446__u2541_((int)(recoveredValue22), (char)(recoveredValue21), (int)(recoveredValue23));
            com.spire.presentation.packages.sprylr recoveredValue25 = recoveredValue24;
            int recoveredValue26 = recoveredValue14 + (1);
            int recoveredValue27 = ((com.spire.presentation.packages.sprylr)(recoveredValue25)).spr_u2020_;
            int recoveredValue28 = (recoveredValue13 + recoveredValue27);
            int recoveredValue29 = recoveredValue28;
            int recoveredValue30 = (int)(recoveredValue29);
            int recoveredValue31 = (int)(recoveredValue26);
            int recoveredValue32 = (int)(recoveredValue26);
            recoveredValue13 = recoveredValue30;
            recoveredValue14 = recoveredValue31;
            recoveredValue15 = recoveredValue32;
            continue looprecoveredValue16;
         }
      }
   }

   public float spr_u2327__u2541_/* $VF was: spr⌧╁ */(String s, float f) {
      return this.spr_u215A__u251D_/* $VF was: spr⅚┝ */(this.spr_u2516__u2540_/* $VF was: spr┖╀ */(s), f);
   }

   public void spr_u2506__u2540_/* $VF was: spr┆╀ */(int i) {
      this.spr_uFEFF__u2014_ = i;
   }

   public float spr_u257D__u2540_/* $VF was: spr╽╀ */(float f) {
      return this.spr_u215A__u251D_/* $VF was: spr⅚┝ */(this.spr_u258F__u00AC_/* $VF was: spr▏¬ */(), f);
   }

   public void spr_u2557__u2524_/* $VF was: spr╗┤ */(int i) {
      this.spr_u2326_ = i;
   }

   public void spr_u2532__u2540_/* $VF was: spr┲╀ */(sprdsp sprdsp) {
   }

   public void spr_u2511__u2524_/* $VF was: spr┑┤ */(int i) {
      this.spr_u21A0_ = i;
   }

   public void spr_u2544__u2541_/* $VF was: spr╄╁ */(boolean i) {
      this.spr_u224B_ = (boolean)i;
   }

   public float spr_u215A__u251D_/* $VF was: spr⅚┝ */(float f, float f1) {
      float f2 = this.spr_u2505__u2507_/* $VF was: spr┅┇ */() / f1;
      return f / f2;
   }

   public void spr_u2504__u2540_/* $VF was: spr┄╀ */(int i) {
      this.spr_u2020_ = i;
   }

   public void spr_u251A__u2524_/* $VF was: spr┚┤ */(int i) {
      this.spr_u232C_ = i;
   }

   public int spr_u253F__u251C_/* $VF was: spr┿├ */() {
      return this.spr_u233B_;
   }

   public void spr_u2046__u2541_/* $VF was: spr⁆╁ */(String s) {
      this.spr_u2042_ = s;
   }

   public void spr_u2327__u2505_/* $VF was: spr⌧┅ */(String s) {
      this.spr_u2327_ = s;
   }

   public void spr_u233E__u2541_/* $VF was: spr⌾╁ */(sprwor sprwor) {
      this.spr_u232B_ = sprwor;
   }

   public int spr_u21C6__u2510_/* $VF was: spr⇆┐ */() {
      return this.spr_u2031_;
   }

   public sprwor spr_u251D__u252D_/* $VF was: spr┝┭ */() {
      return this.spr_u232B_;
   }

   public boolean spr_u2505__u251C_/* $VF was: spr┅├ */() {
      return this.spr_u2030_;
   }

   private static int spr_u258B__u2540_(int arg0, int arg1, com.spire.presentation.packages.sprijr arg2) {
      com.spire.presentation.packages.sprgor[] recoveredValue0 = ((com.spire.presentation.packages.sprijr)(arg2)).spr_u2026_;
      if (recoveredValue0 == null) {
         return (int)(-1);
      } else {
         com.spire.presentation.packages.sprgor[] recoveredValue1 = ((com.spire.presentation.packages.sprijr)(arg2)).spr_u2026_;
         int recoveredValue2 = recoveredValue1.length;
         if (recoveredValue2 <= 0) {
            return (int)(-1);
         } else {
            com.spire.presentation.packages.sprgor[] recoveredValue3 = ((com.spire.presentation.packages.sprijr)(arg2)).spr_u2026_;
            com.spire.presentation.packages.sprgor[] recoveredValue4 = recoveredValue3;
            int recoveredValue5 = recoveredValue3.length;
            int recoveredValue6 = recoveredValue5;
            int recoveredValue7 = 0;
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(0);
            looprecoveredValue10: while (true) {
               if (recoveredValue9 >= recoveredValue6) {
                  return (int)(-1);
               } else {
                  com.spire.presentation.packages.sprgor recoveredValue11 = recoveredValue4[recoveredValue8];
                  com.spire.presentation.packages.sprgor recoveredValue12 = recoveredValue11;
                  byte recoveredValue13 = ((com.spire.presentation.packages.sprgor)(recoveredValue11)).spr_u203C_;
                  int recoveredValue14 = (recoveredValue13 & 255);
                  if (recoveredValue14 != arg1) {
                     int recoveredValue15 = recoveredValue8 + (1);
                     int recoveredValue16 = (int)(recoveredValue15);
                     int recoveredValue17 = (int)(recoveredValue15);
                     recoveredValue8 = recoveredValue16;
                     recoveredValue9 = recoveredValue17;
                     continue looprecoveredValue10;
                  } else {
                     byte[] recoveredValue18 = ((com.spire.presentation.packages.sprgor)(recoveredValue12)).spr_u2031_;
                     int recoveredValue19 = recoveredValue18.length;
                     if (arg0 >= recoveredValue19) {
                        int recoveredValue20 = recoveredValue8 + (1);
                        int recoveredValue21 = (int)(recoveredValue20);
                        int recoveredValue22 = (int)(recoveredValue20);
                        recoveredValue8 = recoveredValue21;
                        recoveredValue9 = recoveredValue22;
                        continue looprecoveredValue10;
                     } else {
                        byte[] recoveredValue23 = ((com.spire.presentation.packages.sprgor)(recoveredValue12)).spr_u2031_;
                        byte recoveredValue24 = recoveredValue23[arg0];
                        int recoveredValue25 = (recoveredValue24 & 255);
                        return (int)(recoveredValue25);
                     }
                  }
               }
            }
         }
      }
   }


   public sprklr() {
      super();
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      this.spr_u2022_ = recoveredValue1;
      return;
   }

   private byte[] spr_u244A__u2541_(java.lang.String arg0, int arg1, int arg2) throws java.lang.Exception {
      if (arg1 < 2) {
         return (byte[])(null);
      } else {
         if (!(arg1 <= 33)) {
            return (byte[])(null);
         }
         java.lang.String recoveredValue0 = arg0;
         java.lang.String recoveredValue23;
         joinrecoveredValue1: {
   if (arg2 != 0) {
            if (arg2 != 1) {
               if (arg2 != 2) {
                  if (arg2 != 3) {
                     recoveredValue23 = (java.lang.String)(arg0);
                     break joinrecoveredValue1;
                  } else {
                     java.lang.String recoveredValue3 = "J4z\u001aqZ5?a\u0017y\u001fvXq\u001fs\u0010";
                     java.lang.String recoveredValue4 = com.spire.presentation.packages.sprjrf.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
                     java.lang.String recoveredValue5 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue4));
                     java.lang.String recoveredValue6 = recoveredValue5;
                     recoveredValue23 = (java.lang.String)(recoveredValue6);
                     break joinrecoveredValue1;
                  }
               } else {
                  java.lang.String recoveredValue8 = "\u0015\r%#.a.&,)";
                  java.lang.String recoveredValue9 = com.spire.presentation.packages.sprqxz.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
                  java.lang.String recoveredValue10 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue9));
                  java.lang.String recoveredValue11 = recoveredValue10;
                  recoveredValue23 = (java.lang.String)(recoveredValue11);
                  break joinrecoveredValue1;
               }
            } else {
               java.lang.String recoveredValue13 = "J4z\u001aqXq\u001fs\u0010";
               java.lang.String recoveredValue14 = com.spire.presentation.packages.sprjrf.spr_u2156__u201C_((java.lang.String)(recoveredValue13));
               java.lang.String recoveredValue15 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue14));
               java.lang.String recoveredValue16 = recoveredValue15;
               recoveredValue23 = (java.lang.String)(recoveredValue16);
               break joinrecoveredValue1;
            }
         } else {
            java.lang.String recoveredValue18 = "\u0010\u0018*-:&.8a.&,)";
            java.lang.String recoveredValue19 = com.spire.presentation.packages.sprqxz.spr_u2156__u201C_((java.lang.String)(recoveredValue18));
            java.lang.String recoveredValue20 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue19));
            java.lang.String recoveredValue21 = recoveredValue20;
            recoveredValue23 = (java.lang.String)(recoveredValue21);
            break joinrecoveredValue1;
         }
         }
         java.lang.Object recoveredValue24 = null;
         com.spire.presentation.packages.spralq recoveredValue25 = com.spire.presentation.packages.sprklr.spr_uFE34_;
         com.spire.presentation.packages.spralq recoveredValue26 = recoveredValue25;
         byte[] recoveredValue64;
         com.spire.presentation.packages.sprvzm recoveredValue65;
         byte[] recoveredValue66;
         byte[] recoveredValue67;
         monitorExitrecoveredValue27: {
   monitorExitrecoveredValue28: {
   synchronized ((java.lang.Object)(recoveredValue25)) {
         com.spire.presentation.packages.spralq recoveredValue29 = com.spire.presentation.packages.sprklr.spr_uFE34_;
         java.lang.Object recoveredValue30 = ((com.spire.presentation.packages.spralq)(recoveredValue29)).get((java.lang.Object)(recoveredValue23));
         if (recoveredValue30 != null) {
            com.spire.presentation.packages.spralq recoveredValue31 = com.spire.presentation.packages.sprklr.spr_uFE34_;
            java.lang.Object recoveredValue32 = ((com.spire.presentation.packages.spralq)(recoveredValue31)).get((java.lang.Object)(recoveredValue23));
            byte[] recoveredValue33 = (byte[])((java.lang.Object)(recoveredValue32));
            byte[] recoveredValue34 = (byte[])((java.lang.Object)(recoveredValue33));
            byte[] recoveredValue35 = recoveredValue34;
            recoveredValue67 = (byte[])(recoveredValue35);
            break monitorExitrecoveredValue28;
         } else {
            com.spire.presentation.packages.sprhdn recoveredValue37 = com.spire.presentation.packages.sprzpr.spr_u2026_;
            com.spire.presentation.packages.sprvzm recoveredValue43;
            joinrecoveredValue38: {
      if (recoveredValue37 != null) {
               com.spire.presentation.packages.sprhdn recoveredValue39 = com.spire.presentation.packages.sprzpr.spr_u2026_;
               com.spire.presentation.packages.sprvzm recoveredValue40 = ((com.spire.presentation.packages.sprhdn)(recoveredValue39)).spr_u232E__u2504_((java.lang.String)(recoveredValue23));
               recoveredValue43 = (com.spire.presentation.packages.sprvzm)(recoveredValue40);
               break joinrecoveredValue38;
            } else {
               recoveredValue43 = (com.spire.presentation.packages.sprvzm)(null);
               break joinrecoveredValue38;
            }
            }
            com.spire.presentation.packages.sprvzm recoveredValue44 = recoveredValue43;
            if (!(recoveredValue44 != null)) {
               byte[] recoveredValue45 = new byte[0];
               byte[] recoveredValue46 = recoveredValue45;
               com.spire.presentation.packages.spralq recoveredValue47 = com.spire.presentation.packages.sprklr.spr_uFE34_;
               java.lang.Object recoveredValue48 = ((com.spire.presentation.packages.spralq)(recoveredValue47)).put((java.lang.Object)(recoveredValue23), (java.lang.Object)(recoveredValue46));
               recoveredValue64 = (byte[])(recoveredValue46);
   recoveredValue65 = (com.spire.presentation.packages.sprvzm)(recoveredValue44);
   recoveredValue66 = (byte[])(recoveredValue46);
               break monitorExitrecoveredValue27;
            }
            com.spire.presentation.packages.sprujo recoveredValue53 = new com.spire.presentation.packages.sprujo((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprhdn)((com.spire.presentation.packages.sprzpr.spr_u2026_))).spr_u252C__u2504_((com.spire.presentation.packages.sprvzm)(recoveredValue44)))));
            com.spire.presentation.packages.sprujo recoveredValue54 = recoveredValue53;
            long recoveredValue55 = ((com.spire.presentation.packages.sprvzm)(recoveredValue44)).spr_u2546__u2504_();
            int recoveredValue56 = (int)(recoveredValue55);
            byte[] recoveredValue57 = new byte[recoveredValue56];
            byte[] recoveredValue58 = recoveredValue57;
            int recoveredValue59 = recoveredValue58.length;
            int recoveredValue60 = ((com.spire.presentation.packages.sprujo)(recoveredValue54)).spr_u2586__u00AC_((byte[])(recoveredValue58), (int)(0), (int)(recoveredValue59));
            com.spire.presentation.packages.spralq recoveredValue61 = com.spire.presentation.packages.sprklr.spr_uFE34_;
            java.lang.Object recoveredValue62 = ((com.spire.presentation.packages.spralq)(recoveredValue61)).put((java.lang.Object)(recoveredValue23), (java.lang.Object)(recoveredValue58));
            recoveredValue67 = (byte[])(recoveredValue58);
            break monitorExitrecoveredValue28;
         }
   
         }
         }
         return (byte[])(recoveredValue67);
   
         }
         return (byte[])(recoveredValue66);
      }
   }
}
