package com.spire.presentation.packages;


import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprcmq;
import com.spire.presentation.packages.sprdfr;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.spretq;
import com.spire.presentation.packages.sprftq;
import com.spire.presentation.packages.sprgga;
import com.spire.presentation.packages.sprhar;
import com.spire.presentation.packages.spriga;
import com.spire.presentation.packages.sprimq;
import com.spire.presentation.packages.sprizq;
import com.spire.presentation.packages.sprjbr;
import com.spire.presentation.packages.sprmrq;
import com.spire.presentation.packages.sprmtq;
import com.spire.presentation.packages.sprnwq;
import com.spire.presentation.packages.sprqdr;
import com.spire.presentation.packages.sprqvq;
import com.spire.presentation.packages.sprqxq;
import com.spire.presentation.packages.sprtsq;
import com.spire.presentation.packages.sprulq;
import com.spire.presentation.packages.sprver;
import com.spire.presentation.packages.sprwtq;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxia;
import com.spire.presentation.packages.spryaa;
import com.spire.presentation.packages.spryja;
import com.spire.presentation.packages.sprylq;
import com.spire.presentation.packages.spryyq;
import com.spire.presentation.packages.sprzpq;
import com.spire.presentation.packages.sprzzq;
public class sprbtq extends sprcmq implements sprgga {
   private sprqdr spr_u2122_;
   private sprmtq spr_u2021_;
   private sprftq spr_u2022_;
   private sprylq spr_u00AE_;
   private spryyq spr_u00A9_;
   private sprwvn spr_u2019_;
   private int spr_u00B6_;
   private spryyq spr_u201C_;
   private sprjbr spr_u2018_;
   private final Object spr_u2020_;
   private final Object spr_u2026_ = new Object();
   private final Object spr_u203C_ = new Object();
   private sprimq spr_u201D_;
   private final Object spr_u2031_ = new Object();

   @Override
   public sprtsq spr_u203C__u00AE_/* $VF was: spr‼® */() {
      return sprnwq.spr_u215C__u2538_/* $VF was: spr⅜┸ */();
   }

   @Override
   public String spr_u25A2__u00A9_/* $VF was: spr▢© */() {
      return this.spr_u2042__u252D_/* $VF was: spr⁂┭ */().spr_u00B6__u00AE_/* $VF was: spr¶® */().spr_u2543__u250E_/* $VF was: spr╃┎ */();
   }

   @Override
   public spriga spr_u00B6__u00AE_/* $VF was: spr¶® */() {
      return this.spr_u2021_;
   }

   public sprbtq(sprjbr sprjbr) {
      this.spr_u2020_ = new Object();
      this.spr_u00AE_ = new sprylq();
      this.spr_u2122_ = new sprqdr();
      this.spr_u2021_ = new sprmtq(this);
      this.spr_u2018_ = sprjbr;
      this.spr_u2019_ = new sprwvn();
      this.spr_u00B6_ = 0;
   }

   public void spr_u257E__u252E_/* $VF was: spr╾┮ */(sprylq sprylq) {
      this.spr_u00AE_ = sprylq;
   }

   @Override
   public String spr_u2156__u00AE_/* $VF was: spr⅖® */() {
      return this.spr_u2042__u252D_/* $VF was: spr⁂┭ */().spr_u00B6__u00AE_/* $VF was: spr¶® */().spr_u322F__u20E0__u250E_/* $VF was: spr㈯⃠┎ */();
   }

   public sprqxq spr_u251C__u252E_/* $VF was: spr├┮ */(String s) {
      sprqxq sprqxq = null;
      if (this.spr_u2042__u252D_/* $VF was: spr⁂┭ */().spr_u00AE__u252F_/* $VF was: spr®┯ */().spr_u201D_.containsKey(s)) {
         sprqxq = this.spr_u2505__u252D_/* $VF was: spr┅┭ */((Integer)this.spr_u2042__u252D_/* $VF was: spr⁂┭ */().spr_u00AE__u252F_/* $VF was: spr®┯ */().spr_u201D_.get(s));
      }

      return sprqxq;
   }

   @Override
   public sprjbr spr_u244A__u00AE_/* $VF was: spr⑊® */() {
      return this.spr_u2018_;
   }

   public sprwvn spr_u25A1__u252E_/* $VF was: spr□┮ */() {
      return this.spr_u2019_;
   }

   @Override
   public double spr_u2103__u00AE_/* $VF was: spr℃® */(String s, double d0) {
      double d1 = 0.0;
      spralq spralq = ((sprimq)this.spr_u2122__u00AE_/* $VF was: spr™® */()).spr_u222B__u00AE_/* $VF was: spr∫® */();

      int a;
      for (int j1 = a = 0; j1 < s.length(); j1 = ++a) {
         String[] ax;
         int j = (ax = sprizq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u2476__u252C_/* $VF was: spr⑶┬ */(s.charAt(a))).length;

         int axx;
         for (int i1 = axx = 0; i1 < j; i1 = ++axx) {
            String s1 = ax[axx];
            if (this instanceof spretq) {
               double axxx;
               if ((axxx = this.spr_u246B__u00AE_/* $VF was: spr⑫® */().spr_u2446__u00AE_/* $VF was: spr⑆® */(new sprzzq(s1))) != 0.0) {
                  d1 += axxx;
                  break;
               }
            } else if (spralq.containsKey(s1)) {
               int l = (Integer)spralq.get(s1);
               sprqxq axxx;
               if ((axxx = this.spr_u21A0__u00AE_/* $VF was: spr↠® */(new sprdfr(l))) != null) {
                  d1 += axxx.spr_u2557__u2538_/* $VF was: spr╗┸ */();
                  break;
               }
            }
         }
      }

      return d1 * d0 / 1000.0;
   }

   public void spr_u250A__u252E_/* $VF was: spr┊┮ */(spryyq spryyq) {
      this.spr_u201C_ = spryyq;
   }

   @Override
   public String spr_u215A__u00A9_/* $VF was: spr⅚© */() {
      return this.spr_u2042__u252D_/* $VF was: spr⁂┭ */().spr_u215A__u00A9_/* $VF was: spr⅚© */();
   }

   @Override
   public spryyq spr_u201C__u00AE_/* $VF was: spr“® */() {
      sprbtq sprbtq;
      if (this.spr_u201C_ == null) {
         synchronized (this.spr_u2026_) {
            if (this.spr_u201C_ == null) {
               this.spr_u201C_ = new spryyq(this.spr_u215A__u00A9_/* $VF was: spr⅚© */());
            }
         }

         sprbtq = this;
      } else {
         sprbtq = this;
      }

      return sprbtq.spr_u201C_;
   }

   @Override
   public spryaa spr_u246B__u00AE_/* $VF was: spr⑫® */() {
      sprbtq sprbtq;
      if (this.spr_u2022_ == null) {
         synchronized (this.spr_u2020_) {
            if (this.spr_u2022_ == null) {
               this.spr_u2022_ = new sprftq(this);
            }
         }

         sprbtq = this;
      } else {
         sprbtq = this;
      }

      return sprbtq.spr_u2022_;
   }

   @Override
   public spryyq spr_u2547__u00AE_/* $VF was: spr╇® */() {
      sprbtq sprbtq;
      if (this.spr_u00A9_ == null) {
         synchronized (this.spr_u203C_) {
            if (this.spr_u00A9_ == null) {
               this.spr_u00A9_ = new spryyq(this.spr_u215A__u00A9_/* $VF was: spr⅚© */());
            }
         }

         sprbtq = this;
      } else {
         sprbtq = this;
      }

      return sprbtq.spr_u00A9_;
   }

   @Override
   public sprqxq spr_u21A0__u00AE_/* $VF was: spr↠® */(sprver sprver) {
      sprzzq a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprver, sprzzq.class)) != null) {
         return this.spr_u251C__u252E_/* $VF was: spr├┮ */(a.spr_u2540_/* $VF was: spr╀ */());
      } else {
         sprdfr ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprver, sprdfr.class)) != null) {
            return this.spr_u2505__u252D_/* $VF was: spr┅┭ */(ax.spr_u2540_/* $VF was: spr╀ */());
         } else {
            throw new sprqvq("Glyph ID is not supported for this font type.");
         }
      }
   }

   public void spr_u224B__u252E_/* $VF was: spr≋┮ */(spryyq spryyq) {
      this.spr_u00A9_ = spryyq;
   }

   public sprylq spr_u2042__u252D_/* $VF was: spr⁂┭ */() {
      return this.spr_u00AE_;
   }

   @Override
   public sprhar spr_u2544__u00AE_/* $VF was: spr╄® */() {
      return sprhar.spr_u2026_;
   }

   @Override
   public int spr_u2155__u00A9_/* $VF was: spr⅕© */() {
      return this.spr_u251C__u252D_/* $VF was: spr├┭ */();
   }

   @Override
   public sprxia spr_u2122__u00AE_/* $VF was: spr™® */() {
      sprbtq sprbtq;
      if (this.spr_u201D_ == null) {
         synchronized (this.spr_u2031_) {
            if (this.spr_u201D_ == null) {
               this.spr_u201D_ = new sprimq(this);
            }
         }

         sprbtq = this;
      } else {
         sprbtq = this;
      }

      return sprbtq.spr_u201D_;
   }

   @Override
   public sprver[] spr_u25A6__u00A9_/* $VF was: spr▦© */() {
      sprver[] asprver = null;
      if (this.spr_u2042__u252D_/* $VF was: spr⁂┭ */().spr_u00AE__u252F_/* $VF was: spr®┯ */() != null && this.spr_u2042__u252D_/* $VF was: spr⁂┭ */().spr_u00AE__u252F_/* $VF was: spr®┯ */().spr_u2031_ != null) {
         sprver[] asprver1 = new sprver[this.spr_u2042__u252D_/* $VF was: spr⁂┭ */().spr_u00AE__u252F_/* $VF was: spr®┯ */().spr_u2031_.length];
         boolean flag = true;
         asprver = asprver1;
         int i = 0;
         sprmrq[] a;
         int j = (a = this.spr_u2042__u252D_/* $VF was: spr⁂┭ */().spr_u00AE__u252F_/* $VF was: spr®┯ */().spr_u2031_).length;

         int ax;
         for (int l = ax = 0; l < j; l = ++ax) {
            sprmrq sprmrq = a[ax];
            int i1 = i;
            sprzzq sprzzq = new sprzzq(sprmrq.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
            i++;
            asprver[i1] = sprzzq;
         }
      }

      return asprver;
   }

   private /* synthetic */ sprqxq spr_u2505__u252D_(int id) {
        sprmrq a = this.spr_u2042__u252D_().spr_u00AE__u252F_().spr_u2031_[id];
        sprqxq a2 = new sprqxq();
        sprulq a3 = new sprulq(this.spr_u2042__u252D_().spr_u252B_().spr_u2591__u252E_());
        sprwtq a4 = new sprwtq((spryja)a3, this, a2);
        a3.spr_u2595__u252F_((sprzpq)a4);
        try {
            this.spr_u2122_.spr_u25A9__u252C_(a.spr_u257D__u2530_());
            a3.spr_u25CD__u00A9_(this.spr_u2122_);
            return a2;
        }
        finally {
            this.spr_u2122_.spr_u2121__u203B_();
        }
    }

   private int spr_u251C__u252D_() {
      int recoveredValue0 = 0;
      com.spire.presentation.packages.sprylq recoveredValue1 = ((com.spire.presentation.packages.sprbtq)(this)).spr_u2042__u252D_();
      com.spire.presentation.packages.sprquq recoveredValue2 = ((com.spire.presentation.packages.sprylq)(recoveredValue1)).spr_u00B6__u00AE_();
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprquq)(recoveredValue2)).spr_u322F__u20E0__u250E_();
      java.lang.String recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprylq recoveredValue5 = ((com.spire.presentation.packages.sprbtq)(this)).spr_u2042__u252D_();
      com.spire.presentation.packages.sprquq recoveredValue6 = ((com.spire.presentation.packages.sprylq)(recoveredValue5)).spr_u00B6__u00AE_();
      double recoveredValue7 = ((com.spire.presentation.packages.sprquq)(recoveredValue6)).spr_u25A7__u2510_();
      double recoveredValue8 = recoveredValue7;
      if (recoveredValue4 == null) {
         if (recoveredValue0 != 0) {
            return (int)(recoveredValue0);
         } else {
            int recoveredValue9 = 1;
            return (int)(recoveredValue9);
         }
      } else {
         java.lang.String recoveredValue10 = ((java.lang.String)(recoveredValue4)).toLowerCase();
         java.lang.String recoveredValue11 = recoveredValue10;
         java.lang.String recoveredValue12 = "bold";
         boolean recoveredValue13 = ((java.lang.String)(recoveredValue10)).contains((java.lang.CharSequence)(recoveredValue12));
         if ((recoveredValue13 ? 1 : 0) == 0) {
            int recoveredValue14 = (recoveredValue8 > 0.0D ? 1 : recoveredValue8 == 0.0D ? 0 : -1);
            if (recoveredValue14 != 0) {
               int recoveredValue15 = (recoveredValue0 | 2);
               int recoveredValue16 = recoveredValue15;
               if (recoveredValue16 != 0) {
                  return (int)(recoveredValue16);
               } else {
                  int recoveredValue17 = 1;
                  return (int)(recoveredValue17);
               }
            } else {
               java.lang.String recoveredValue18 = "italic";
               boolean recoveredValue19 = ((java.lang.String)(recoveredValue11)).contains((java.lang.CharSequence)(recoveredValue18));
               if ((recoveredValue19 ? 1 : 0) != 0) {
                  int recoveredValue20 = (recoveredValue0 | 2);
                  int recoveredValue21 = recoveredValue20;
                  if (recoveredValue21 != 0) {
                     return (int)(recoveredValue21);
                  } else {
                     int recoveredValue22 = 1;
                     return (int)(recoveredValue22);
                  }
               } else {
                  java.lang.String recoveredValue23 = "oblique";
                  boolean recoveredValue24 = ((java.lang.String)(recoveredValue11)).contains((java.lang.CharSequence)(recoveredValue23));
                  if ((recoveredValue24 ? 1 : 0) == 0) {
                     if (recoveredValue0 != 0) {
                        return (int)(recoveredValue0);
                     } else {
                        int recoveredValue25 = 1;
                        return (int)(recoveredValue25);
                     }
                  } else {
                     int recoveredValue26 = (recoveredValue0 | 2);
                     int recoveredValue27 = recoveredValue26;
                     if (recoveredValue27 != 0) {
                        return (int)(recoveredValue27);
                     } else {
                        int recoveredValue28 = 1;
                        return (int)(recoveredValue28);
                     }
                  }
               }
            }
         } else {
            int recoveredValue29 = (recoveredValue0 | 4);
            int recoveredValue30 = recoveredValue29;
            int recoveredValue31 = (recoveredValue8 > 0.0D ? 1 : recoveredValue8 == 0.0D ? 0 : -1);
            if (recoveredValue31 != 0) {
               int recoveredValue32 = (recoveredValue30 | 2);
               int recoveredValue33 = recoveredValue32;
               if (recoveredValue33 != 0) {
                  return (int)(recoveredValue33);
               } else {
                  int recoveredValue34 = 1;
                  return (int)(recoveredValue34);
               }
            } else {
               java.lang.String recoveredValue35 = "italic";
               boolean recoveredValue36 = ((java.lang.String)(recoveredValue11)).contains((java.lang.CharSequence)(recoveredValue35));
               if ((recoveredValue36 ? 1 : 0) != 0) {
                  int recoveredValue37 = (recoveredValue30 | 2);
                  int recoveredValue38 = recoveredValue37;
                  if (recoveredValue38 != 0) {
                     return (int)(recoveredValue38);
                  } else {
                     int recoveredValue39 = 1;
                     return (int)(recoveredValue39);
                  }
               } else {
                  java.lang.String recoveredValue40 = "oblique";
                  boolean recoveredValue41 = ((java.lang.String)(recoveredValue11)).contains((java.lang.CharSequence)(recoveredValue40));
                  if ((recoveredValue41 ? 1 : 0) == 0) {
                     if (recoveredValue30 != 0) {
                        return (int)(recoveredValue30);
                     } else {
                        int recoveredValue42 = 1;
                        return (int)(recoveredValue42);
                     }
                  } else {
                     int recoveredValue43 = (recoveredValue30 | 2);
                     int recoveredValue44 = recoveredValue43;
                     if (recoveredValue44 != 0) {
                        return (int)(recoveredValue44);
                     } else {
                        int recoveredValue45 = 1;
                        return (int)(recoveredValue45);
                     }
                  }
               }
            }
         }
      }
   }
}
