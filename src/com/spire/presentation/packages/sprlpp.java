package com.spire.presentation.packages;


import com.spire.presentation.packages.sprakia;
import com.spire.presentation.packages.sprcnp;
import com.spire.presentation.packages.sprhqba;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprwxp;
import com.spire.presentation.packages.spryxp;
@sprtea
public class sprlpp {
   private int spr_u2122_;
   private int spr_u2021_;
   private Object[] spr_u2022_;
   private int[] spr_u00AE_;
   private int spr_u00A9_;
   private int spr_u2019_;
   private int[] spr_u00B6_;
   private sprwxp spr_u201C_;
   private static final int spr_u2018_ = -1;
   private static Object spr_u2020_;
   private Object[] spr_u2026_;
   private static Object spr_u203C_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();
   private int[] spr_u201D_;
   private static Object spr_u2031_;

   public sprlpp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprakia.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\bE\bV\u0000A\u0010"));
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   public void spr_u252E__u2521_(java.lang.Object arg0, java.lang.Object arg1) {
      this.spr_u2513__u2529_((java.lang.Object)(arg0), (java.lang.Object)(arg1), (boolean)(((0 & 1) != 0)));
      return;
   }

   public static boolean spr_u252F__u2521_/* $VF was: spr┯┡ */(Object object) {
      return spr_u2584__u2521_/* $VF was: spr▄┡ */(object, spr_u203C_);
   }

   public sprcnp spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprcnp(this);
   }

   public boolean spr_u2543__u2525_/* $VF was: spr╃┥ */(Object object) {
      int i;
      for (int j = i = 0; j < this.spr_u2122_; j = ++i) {
         if (this.spr_u00AE_[i] >= 0 && spr_u2584__u2521_/* $VF was: spr▄┡ */(this.spr_u2022_[i], object)) {
            return true;
         }
      }

      return false;
   }

   public boolean spr_u253F__u00A9_/* $VF was: spr┿© */(Object object) {
      spr_u258D__u2522_/* $VF was: spr▍┢ */(object);
      if (this.spr_u201D_ != null) {
         int i;
         int j = (i = this.spr_u252B__u2018_/* $VF was: spr┫‘ */(object)) % this.spr_u201D_.length;
         int k = -1;

         int l;
         for (int i1 = l = this.spr_u201D_[j]; i1 >= 0; i1 = l = this.spr_u00B6_[l]) {
            if (this.spr_u00AE_[l] == i && this.spr_u2525__u2521_/* $VF was: spr┥┡ */(this.spr_u2026_[l], object)) {
               sprlpp sprlpp;
               if (k < 0) {
                  sprlpp = this;
                  this.spr_u201D_[j] = this.spr_u00B6_[l];
               } else {
                  sprlpp = this;
                  this.spr_u00B6_[k] = this.spr_u00B6_[l];
               }

               sprlpp.spr_u00AE_[l] = -1;
               this.spr_u00B6_[l] = this.spr_u2021_;
               this.spr_u2026_[l] = spr_u2031_;
               this.spr_u2022_[l] = spr_u2020_;
               this.spr_u2021_ = l;
               this.spr_u00A9_++;
               this.spr_u2019_++;
               return true;
            }

            k = l;
         }
      }

      return false;
   }

   public Iterable spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      if (this.spr_u201C_ == null) {
         this.spr_u201C_ = new sprwxp(this);
      }

      return this.spr_u201C_;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2122_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u201D_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u00AE_, 0, this.spr_u2122_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u00B6_, 0, this.spr_u2122_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2026_, 0, this.spr_u2122_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2022_, 0, this.spr_u2122_);
         this.spr_u2021_ = -1;
         this.spr_u2122_ = 0;
         this.spr_u00A9_ = 0;
         this.spr_u2019_++;
      }
   }

   public sprlpp(sprlpp sprlpp) {
      this(sprlpp != null ? sprlpp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprlpp, sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("_VXKRPU^IF"));
      sprcnp sprcnpx;
      sprcnp sprcnpx__local112_14 = sprcnpx = sprlpp.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprcnpx__local112_14.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         Object object = sprcnpx__local112_14.spr_u2594__u2521_/* $VF was: spr▔┡ */();
         sprcnpx__local112_14 = sprcnpx__local112_14;
         this.spr_u2504__u2521_/* $VF was: spr┄┡ */(object, sprcnpx__local112_14.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   public void spr_u2504__u2521_(java.lang.Object arg0, java.lang.Object arg1) {
      this.spr_u2513__u2529_((java.lang.Object)(arg0), (java.lang.Object)(arg1), (boolean)(((1 & 1) != 0)));
      return;
   }

   public java.lang.Object spr_u2580__u2521_(java.lang.Object arg0) {
      int recoveredValue0 = this.spr_u25A4__u2521_((java.lang.Object)(arg0));
      int recoveredValue1 = recoveredValue0;
      if (recoveredValue0 < 0) {
         java.lang.Object recoveredValue2 = com.spire.presentation.packages.sprlpp.spr_u203C_;
         return (java.lang.Object)(recoveredValue2);
      } else {
         java.lang.Object[] recoveredValue3 = this.spr_u2022_;
         java.lang.Object recoveredValue4 = recoveredValue3[recoveredValue1];
         return (java.lang.Object)(recoveredValue4);
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2122_ - this.spr_u00A9_;
   }

   public sprlpp() {
      this(0);
   }

   public boolean spr_u215F__u00AC_(java.lang.Object arg0) {
      int recoveredValue0 = this.spr_u25A4__u2521_((java.lang.Object)(arg0));
      if (recoveredValue0 < 0) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }

   private static Object spr_u322C__u20DD__u2521_() {
      return null;
   }

   public static /* synthetic */ int spr_u2519__u2522_(sprlpp arg0) {
        return arg0.spr_u2019_;
    }

   private static /* synthetic */ boolean spr_u2584__u2521_(Object arg0, Object arg1) {
        if (arg0 == null) {
            return arg1 == null;
        }
        return arg0.equals(arg1);
    }

   private void spr_u251D__u2521_(int[] buckets) {
      int length = buckets.length;
      int index = 0;
      while (index < length) {
         buckets[index++] = -1;
      }
   }


   private int spr_u252B__u2018_(Object value) { return value.hashCode() & 2147483647; }

   public static java.lang.Object[] spr_u2544__u2529_(com.spire.presentation.packages.sprlpp arg0) {
      java.lang.Object[] recoveredValue0 = arg0.spr_u2022_;
      return recoveredValue0;
   }

   public static int[] spr_u252C__u2529_(com.spire.presentation.packages.sprlpp arg0) {
      int[] recoveredValue0 = arg0.spr_u00AE_;
      return recoveredValue0;
   }

   public static java.lang.Object[] spr_u2031__u2522_(com.spire.presentation.packages.sprlpp arg0) {
      java.lang.Object[] recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }

   public static int spr_u2446__u2522_(com.spire.presentation.packages.sprlpp arg0) {
      int recoveredValue0 = arg0.spr_u2122_;
      return recoveredValue0;
   }

   private boolean spr_u2525__u2521_(java.lang.Object arg0, java.lang.Object arg1) {
      boolean recoveredValue0 = ((java.lang.Object)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }

   private void spr_u25A5__u222E_(int arg0) {
      int recoveredValue0 = com.spire.presentation.packages.spryxp.spr_u25A7__u2523_((int)(arg0));
      int recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = new int[recoveredValue1];
      this.spr_u201D_ = recoveredValue2;
      int[] recoveredValue3 = this.spr_u201D_;
      this.spr_u251D__u2521_((int[])(recoveredValue3));
      int[] recoveredValue4 = new int[recoveredValue1];
      this.spr_u00AE_ = recoveredValue4;
      int[] recoveredValue5 = new int[recoveredValue1];
      this.spr_u00B6_ = recoveredValue5;
      java.lang.Object[] recoveredValue6 = new java.lang.Object[recoveredValue0];
      this.spr_u2026_ = recoveredValue6;
      java.lang.Object[] recoveredValue7 = new java.lang.Object[recoveredValue1];
      this.spr_u2022_ = recoveredValue7;
      this.spr_u2021_ = -1;
      return;
   }

   private static void spr_u258D__u2522_(java.lang.Object arg0) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue2 = new java.lang.NullPointerException((java.lang.String)(("key")));
         throw recoveredValue2;
      }
      return;
   }

   private int spr_u25A4__u2521_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprlpp.spr_u258D__u2522_((java.lang.Object)(arg0));
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
      if (recoveredValue0 == null) {
         return (int)(-1);
      } else {
         int recoveredValue1 = this.spr_u252B__u2018_((java.lang.Object)(arg0));
         int recoveredValue2 = recoveredValue1;
         int[] recoveredValue3 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
         int[] recoveredValue4 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
         int recoveredValue5 = recoveredValue4.length;
         int recoveredValue6 = (recoveredValue2 % recoveredValue5);
         int recoveredValue7 = recoveredValue3[recoveredValue6];
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (int)(recoveredValue8);
         int recoveredValue10 = (int)(recoveredValue7);
         looprecoveredValue11: while (true) {
            if (recoveredValue10 < 0) {
               return (int)(-1);
            } else {
               int[] recoveredValue12 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00AE_;
               int recoveredValue13 = recoveredValue12[recoveredValue9];
               if (recoveredValue13 != recoveredValue2) {
                  int[] recoveredValue14 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_;
                  int recoveredValue15 = recoveredValue14[recoveredValue9];
                  int recoveredValue16 = recoveredValue15;
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(recoveredValue15);
                  recoveredValue9 = recoveredValue17;
                  recoveredValue10 = recoveredValue18;
                  continue looprecoveredValue11;
               } else {
                  java.lang.Object[] recoveredValue19 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2026_;
                  java.lang.Object recoveredValue20 = recoveredValue19[recoveredValue9];
                  boolean recoveredValue21 = this.spr_u2525__u2521_((java.lang.Object)(recoveredValue20), (java.lang.Object)(arg0));
                  if ((recoveredValue21 ? 1 : 0) == 0) {
                     int[] recoveredValue22 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_;
                     int recoveredValue23 = recoveredValue22[recoveredValue9];
                     int recoveredValue24 = recoveredValue23;
                     int recoveredValue25 = (int)(recoveredValue24);
                     int recoveredValue26 = (int)(recoveredValue23);
                     recoveredValue9 = recoveredValue25;
                     recoveredValue10 = recoveredValue26;
                     continue looprecoveredValue11;
                  } else {
                     return (int)(recoveredValue9);
                  }
               }
            }
         }
      }
   }

   private void spr_u2513__u2529_(java.lang.Object arg0, java.lang.Object arg1, boolean arg2) {
      com.spire.presentation.packages.sprlpp.spr_u258D__u2522_((java.lang.Object)(arg0));
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
      if (recoveredValue0 != null) {
         int recoveredValue1 = this.spr_u252B__u2018_((java.lang.Object)(arg0));
         int recoveredValue2 = recoveredValue1;
         int[] recoveredValue3 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
         int[] recoveredValue4 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
         int recoveredValue5 = recoveredValue4.length;
         int recoveredValue6 = (recoveredValue2 % recoveredValue5);
         int recoveredValue7 = recoveredValue3[recoveredValue6];
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (int)(recoveredValue8);
         int recoveredValue10 = (int)(recoveredValue7);
         looprecoveredValue11: while (true) {
            if (recoveredValue10 < 0) {
               int recoveredValue12 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00A9_;
               if (recoveredValue12 <= 0) {
                  int recoveredValue13 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
                  int[] recoveredValue14 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00AE_;
                  int recoveredValue15 = recoveredValue14.length;
                  if (recoveredValue13 != recoveredValue15) {
                     int recoveredValue16 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
                     int recoveredValue17 = recoveredValue16;
                     int recoveredValue18 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
                     int recoveredValue19 = (recoveredValue18 + 1);
                     ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_ = recoveredValue19;
                     int[] recoveredValue20 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                     int recoveredValue21 = recoveredValue20.length;
                     int recoveredValue22 = (recoveredValue2 % recoveredValue21);
                     int recoveredValue23 = recoveredValue22;
                     int[] recoveredValue24 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00AE_;
                     recoveredValue24[recoveredValue17] = recoveredValue2;
                     int[] recoveredValue25 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_;
                     int[] recoveredValue26 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                     int recoveredValue27 = recoveredValue26[recoveredValue23];
                     recoveredValue25[recoveredValue17] = recoveredValue27;
                     java.lang.Object[] recoveredValue28 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2026_;
                     ((java.lang.Object[])(recoveredValue28))[recoveredValue17] = arg0;
                     java.lang.Object[] recoveredValue29 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2022_;
                     ((java.lang.Object[])(recoveredValue29))[recoveredValue17] = arg1;
                     int[] recoveredValue30 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                     recoveredValue30[recoveredValue23] = recoveredValue17;
                     int recoveredValue31 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_;
                     int recoveredValue32 = (recoveredValue31 + 1);
                     ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_ = recoveredValue32;
                     return;
                  } else {
                     this.spr_u2021__u251E_();
                     int recoveredValue33 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
                     int recoveredValue34 = recoveredValue33;
                     int recoveredValue35 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
                     int recoveredValue36 = (recoveredValue35 + 1);
                     ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_ = recoveredValue36;
                     int[] recoveredValue37 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                     int recoveredValue38 = recoveredValue37.length;
                     int recoveredValue39 = (recoveredValue2 % recoveredValue38);
                     int recoveredValue40 = recoveredValue39;
                     int[] recoveredValue41 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00AE_;
                     recoveredValue41[recoveredValue34] = recoveredValue2;
                     int[] recoveredValue42 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_;
                     int[] recoveredValue43 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                     int recoveredValue44 = recoveredValue43[recoveredValue40];
                     recoveredValue42[recoveredValue34] = recoveredValue44;
                     java.lang.Object[] recoveredValue45 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2026_;
                     ((java.lang.Object[])(recoveredValue45))[recoveredValue34] = arg0;
                     java.lang.Object[] recoveredValue46 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2022_;
                     ((java.lang.Object[])(recoveredValue46))[recoveredValue34] = arg1;
                     int[] recoveredValue47 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                     recoveredValue47[recoveredValue40] = recoveredValue34;
                     int recoveredValue48 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_;
                     int recoveredValue49 = (recoveredValue48 + 1);
                     ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_ = recoveredValue49;
                     return;
                  }
               } else {
                  int recoveredValue50 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2021_;
                  int recoveredValue51 = recoveredValue50;
                  int[] recoveredValue52 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_;
                  int recoveredValue53 = recoveredValue52[recoveredValue51];
                  ((com.spire.presentation.packages.sprlpp)(this)).spr_u2021_ = recoveredValue53;
                  int recoveredValue54 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00A9_;
                  int recoveredValue55 = (recoveredValue54 - 1);
                  ((com.spire.presentation.packages.sprlpp)(this)).spr_u00A9_ = recoveredValue55;
                  int[] recoveredValue56 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                  int recoveredValue57 = recoveredValue56.length;
                  int recoveredValue58 = (recoveredValue2 % recoveredValue57);
                  int recoveredValue59 = recoveredValue58;
                  int[] recoveredValue60 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00AE_;
                  recoveredValue60[recoveredValue51] = recoveredValue2;
                  int[] recoveredValue61 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_;
                  int[] recoveredValue62 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                  int recoveredValue63 = recoveredValue62[recoveredValue59];
                  recoveredValue61[recoveredValue51] = recoveredValue63;
                  java.lang.Object[] recoveredValue64 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2026_;
                  ((java.lang.Object[])(recoveredValue64))[recoveredValue51] = arg0;
                  java.lang.Object[] recoveredValue65 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2022_;
                  ((java.lang.Object[])(recoveredValue65))[recoveredValue51] = arg1;
                  int[] recoveredValue66 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                  recoveredValue66[recoveredValue59] = recoveredValue51;
                  int recoveredValue67 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_;
                  int recoveredValue68 = (recoveredValue67 + 1);
                  ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_ = recoveredValue68;
                  return;
               }
            } else {
               int[] recoveredValue69 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00AE_;
               int recoveredValue70 = recoveredValue69[recoveredValue9];
               if (recoveredValue70 != recoveredValue2) {
                  int[] recoveredValue71 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_;
                  int recoveredValue72 = recoveredValue71[recoveredValue9];
                  int recoveredValue73 = recoveredValue72;
                  int recoveredValue74 = (int)(recoveredValue73);
                  int recoveredValue75 = (int)(recoveredValue72);
                  recoveredValue9 = recoveredValue74;
                  recoveredValue10 = recoveredValue75;
                  continue looprecoveredValue11;
               } else {
                  java.lang.Object[] recoveredValue76 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2026_;
                  java.lang.Object recoveredValue77 = recoveredValue76[recoveredValue9];
                  boolean recoveredValue78 = this.spr_u2525__u2521_((java.lang.Object)(recoveredValue77), (java.lang.Object)(arg0));
                  if (!((recoveredValue78 ? 1 : 0) == 0)) {
                     if (!((arg2 ? 1 : 0) == 0)) {
                        java.lang.IllegalStateException recoveredValue82 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprakia.spr_u2156__u201C_((java.lang.String)(("tIC\bY\u001cPIB\u0000A\u0001\u0015\u001d]\f\u0015\u001aE\fV\u0000S\u0000P\r\u0015\u0002P\u0010\u0015\u0001T\u001a\u0015\bY\u001bP\bQ\u0010\u0015\u000bP\f[IT\rQ\fQG"))))));
                        throw recoveredValue82;
                     }
                     java.lang.Object[] recoveredValue83 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2022_;
                     ((java.lang.Object[])(recoveredValue83))[recoveredValue9] = arg1;
                     int recoveredValue84 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_;
                     int recoveredValue85 = (recoveredValue84 + 1);
                     ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_ = recoveredValue85;
                     return;
                  }
                  int[] recoveredValue86 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_;
                  int recoveredValue87 = recoveredValue86[recoveredValue9];
                  int recoveredValue88 = recoveredValue87;
                  int recoveredValue89 = (int)(recoveredValue88);
                  int recoveredValue90 = (int)(recoveredValue87);
                  recoveredValue9 = recoveredValue89;
                  recoveredValue10 = recoveredValue90;
                  continue looprecoveredValue11;
               }
            }
         }
      } else {
         this.spr_u25A5__u222E_((int)(0));
         int recoveredValue91 = this.spr_u252B__u2018_((java.lang.Object)(arg0));
         int recoveredValue92 = recoveredValue91;
         int[] recoveredValue93 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
         int[] recoveredValue94 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
         int recoveredValue95 = recoveredValue94.length;
         int recoveredValue96 = (recoveredValue92 % recoveredValue95);
         int recoveredValue97 = recoveredValue93[recoveredValue96];
         int recoveredValue98 = recoveredValue97;
         int recoveredValue99 = (int)(recoveredValue98);
         int recoveredValue100 = (int)(recoveredValue97);
         looprecoveredValue101: while (true) {
            if (recoveredValue100 < 0) {
               int recoveredValue102 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00A9_;
               if (recoveredValue102 <= 0) {
                  int recoveredValue103 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
                  int[] recoveredValue104 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00AE_;
                  int recoveredValue105 = recoveredValue104.length;
                  if (recoveredValue103 != recoveredValue105) {
                     int recoveredValue106 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
                     int recoveredValue107 = recoveredValue106;
                     int recoveredValue108 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
                     int recoveredValue109 = (recoveredValue108 + 1);
                     ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_ = recoveredValue109;
                     int[] recoveredValue110 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                     int recoveredValue111 = recoveredValue110.length;
                     int recoveredValue112 = (recoveredValue92 % recoveredValue111);
                     int recoveredValue113 = recoveredValue112;
                     int[] recoveredValue114 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00AE_;
                     recoveredValue114[recoveredValue107] = recoveredValue92;
                     int[] recoveredValue115 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_;
                     int[] recoveredValue116 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                     int recoveredValue117 = recoveredValue116[recoveredValue113];
                     recoveredValue115[recoveredValue107] = recoveredValue117;
                     java.lang.Object[] recoveredValue118 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2026_;
                     ((java.lang.Object[])(recoveredValue118))[recoveredValue107] = arg0;
                     java.lang.Object[] recoveredValue119 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2022_;
                     ((java.lang.Object[])(recoveredValue119))[recoveredValue107] = arg1;
                     int[] recoveredValue120 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                     recoveredValue120[recoveredValue113] = recoveredValue107;
                     int recoveredValue121 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_;
                     int recoveredValue122 = (recoveredValue121 + 1);
                     ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_ = recoveredValue122;
                     return;
                  } else {
                     this.spr_u2021__u251E_();
                     int recoveredValue123 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
                     int recoveredValue124 = recoveredValue123;
                     int recoveredValue125 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
                     int recoveredValue126 = (recoveredValue125 + 1);
                     ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_ = recoveredValue126;
                     int[] recoveredValue127 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                     int recoveredValue128 = recoveredValue127.length;
                     int recoveredValue129 = (recoveredValue92 % recoveredValue128);
                     int recoveredValue130 = recoveredValue129;
                     int[] recoveredValue131 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00AE_;
                     recoveredValue131[recoveredValue124] = recoveredValue92;
                     int[] recoveredValue132 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_;
                     int[] recoveredValue133 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                     int recoveredValue134 = recoveredValue133[recoveredValue130];
                     recoveredValue132[recoveredValue124] = recoveredValue134;
                     java.lang.Object[] recoveredValue135 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2026_;
                     ((java.lang.Object[])(recoveredValue135))[recoveredValue124] = arg0;
                     java.lang.Object[] recoveredValue136 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2022_;
                     ((java.lang.Object[])(recoveredValue136))[recoveredValue124] = arg1;
                     int[] recoveredValue137 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                     recoveredValue137[recoveredValue130] = recoveredValue124;
                     int recoveredValue138 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_;
                     int recoveredValue139 = (recoveredValue138 + 1);
                     ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_ = recoveredValue139;
                     return;
                  }
               } else {
                  int recoveredValue140 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2021_;
                  int recoveredValue141 = recoveredValue140;
                  int[] recoveredValue142 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_;
                  int recoveredValue143 = recoveredValue142[recoveredValue141];
                  ((com.spire.presentation.packages.sprlpp)(this)).spr_u2021_ = recoveredValue143;
                  int recoveredValue144 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00A9_;
                  int recoveredValue145 = (recoveredValue144 - 1);
                  ((com.spire.presentation.packages.sprlpp)(this)).spr_u00A9_ = recoveredValue145;
                  int[] recoveredValue146 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                  int recoveredValue147 = recoveredValue146.length;
                  int recoveredValue148 = (recoveredValue92 % recoveredValue147);
                  int recoveredValue149 = recoveredValue148;
                  int[] recoveredValue150 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00AE_;
                  recoveredValue150[recoveredValue141] = recoveredValue92;
                  int[] recoveredValue151 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_;
                  int[] recoveredValue152 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                  int recoveredValue153 = recoveredValue152[recoveredValue149];
                  recoveredValue151[recoveredValue141] = recoveredValue153;
                  java.lang.Object[] recoveredValue154 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2026_;
                  ((java.lang.Object[])(recoveredValue154))[recoveredValue141] = arg0;
                  java.lang.Object[] recoveredValue155 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2022_;
                  ((java.lang.Object[])(recoveredValue155))[recoveredValue141] = arg1;
                  int[] recoveredValue156 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_;
                  recoveredValue156[recoveredValue149] = recoveredValue141;
                  int recoveredValue157 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_;
                  int recoveredValue158 = (recoveredValue157 + 1);
                  ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_ = recoveredValue158;
                  return;
               }
            } else {
               int[] recoveredValue159 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00AE_;
               int recoveredValue160 = recoveredValue159[recoveredValue99];
               if (recoveredValue160 != recoveredValue92) {
                  int[] recoveredValue161 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_;
                  int recoveredValue162 = recoveredValue161[recoveredValue99];
                  int recoveredValue163 = recoveredValue162;
                  int recoveredValue164 = (int)(recoveredValue163);
                  int recoveredValue165 = (int)(recoveredValue162);
                  recoveredValue99 = recoveredValue164;
                  recoveredValue100 = recoveredValue165;
                  continue looprecoveredValue101;
               } else {
                  java.lang.Object[] recoveredValue166 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2026_;
                  java.lang.Object recoveredValue167 = recoveredValue166[recoveredValue99];
                  boolean recoveredValue168 = this.spr_u2525__u2521_((java.lang.Object)(recoveredValue167), (java.lang.Object)(arg0));
                  if (!((recoveredValue168 ? 1 : 0) == 0)) {
                     if (!((arg2 ? 1 : 0) == 0)) {
                        java.lang.IllegalStateException recoveredValue172 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprakia.spr_u2156__u201C_((java.lang.String)(("tIC\bY\u001cPIB\u0000A\u0001\u0015\u001d]\f\u0015\u001aE\fV\u0000S\u0000P\r\u0015\u0002P\u0010\u0015\u0001T\u001a\u0015\bY\u001bP\bQ\u0010\u0015\u000bP\f[IT\rQ\fQG"))))));
                        throw recoveredValue172;
                     }
                     java.lang.Object[] recoveredValue173 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2022_;
                     ((java.lang.Object[])(recoveredValue173))[recoveredValue99] = arg1;
                     int recoveredValue174 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_;
                     int recoveredValue175 = (recoveredValue174 + 1);
                     ((com.spire.presentation.packages.sprlpp)(this)).spr_u2019_ = recoveredValue175;
                     return;
                  }
                  int[] recoveredValue176 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_;
                  int recoveredValue177 = recoveredValue176[recoveredValue99];
                  int recoveredValue178 = recoveredValue177;
                  int recoveredValue179 = (int)(recoveredValue178);
                  int recoveredValue180 = (int)(recoveredValue177);
                  recoveredValue99 = recoveredValue179;
                  recoveredValue100 = recoveredValue180;
                  continue looprecoveredValue101;
               }
            }
         }
      }
   }

   private void spr_u2021__u251E_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
      int recoveredValue1 = (recoveredValue0 * 2);
      int recoveredValue2 = com.spire.presentation.packages.spryxp.spr_u25A7__u2523_((int)(recoveredValue1));
      int recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = new int[recoveredValue2];
      int[] recoveredValue5 = recoveredValue4;
      this.spr_u251D__u2521_((int[])(recoveredValue4));
      int[] recoveredValue6 = new int[recoveredValue3];
      int[] recoveredValue7 = recoveredValue6;
      int[] recoveredValue8 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u00AE_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue8), (int)(0), (java.lang.Object)(recoveredValue7), (int)(0), (int)(recoveredValue9));
      int[] recoveredValue10 = new int[recoveredValue3];
      int[] recoveredValue11 = recoveredValue10;
      java.lang.Object[] recoveredValue12 = new java.lang.Object[recoveredValue3];
      java.lang.Object[] recoveredValue13 = recoveredValue12;
      java.lang.Object[] recoveredValue14 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2026_;
      int recoveredValue15 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue14), (int)(0), (java.lang.Object)(recoveredValue13), (int)(0), (int)(recoveredValue15));
      java.lang.Object[] recoveredValue16 = new java.lang.Object[recoveredValue3];
      java.lang.Object[] recoveredValue17 = recoveredValue16;
      java.lang.Object[] recoveredValue18 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2022_;
      int recoveredValue19 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue18), (int)(0), (java.lang.Object)(recoveredValue17), (int)(0), (int)(recoveredValue19));
      int recoveredValue20 = 0;
      int recoveredValue21 = (int)(recoveredValue20);
      int recoveredValue22 = (int)(0);
      looprecoveredValue23: while (true) {
         int recoveredValue24 = ((com.spire.presentation.packages.sprlpp)(this)).spr_u2122_;
         if (recoveredValue22 >= recoveredValue24) {
            ((com.spire.presentation.packages.sprlpp)(this)).spr_u201D_ = recoveredValue5;
            ((com.spire.presentation.packages.sprlpp)(this)).spr_u00AE_ = recoveredValue7;
            ((com.spire.presentation.packages.sprlpp)(this)).spr_u00B6_ = recoveredValue11;
            ((com.spire.presentation.packages.sprlpp)(this)).spr_u2026_ = recoveredValue13;
            ((com.spire.presentation.packages.sprlpp)(this)).spr_u2022_ = recoveredValue17;
            return;
         } else {
            int recoveredValue25 = recoveredValue7[recoveredValue21];
            int recoveredValue26 = (recoveredValue25 % recoveredValue3);
            int recoveredValue27 = recoveredValue26;
            int recoveredValue28 = recoveredValue5[recoveredValue27];
            recoveredValue11[recoveredValue21] = recoveredValue28;
            int recoveredValue29 = recoveredValue21 + (1);
            recoveredValue5[recoveredValue27] = recoveredValue21;
            int recoveredValue30 = (int)(recoveredValue29);
            int recoveredValue31 = (int)(recoveredValue29);
            recoveredValue21 = recoveredValue30;
            recoveredValue22 = recoveredValue31;
            continue looprecoveredValue23;
         }
      }
   }
}
