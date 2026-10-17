package com.spire.presentation.packages;

import java.util.Iterator;

public class sprbwz {
   private boolean spr_u2018_;
   private boolean spr_u2020_;
   private sprtyo spr_u2026_;
   private boolean spr_u203C_;
   private int spr_u201D_ = -1;
   private sprtyo spr_u2031_;

   public void spr_u06E9__u25D0_/* $VF was: spr۩◐ */(sprzja sprzja) {
      if (this.spr_u2026_ != null) {
         Iterator a;
         Iterator iterator1 = a = this.spr_u2026_.spr_u257C__u00AC_/* $VF was: spr╼¬ */().iterator();

         while (iterator1.hasNext()) {
            String ax = (String)a.next();
            iterator1 = a;
            sprzja.spr_u2444__u00A7_/* $VF was: spr⑄§ */(ax, this.spr_u2026_.spr_u2447__u00A9_/* $VF was: spr⑇© */(ax));
         }
      }

      if (this.spr_u2031_ != null) {
         for (Object __recoveredObject26 : this.spr_u2031_.spr_u257C__u00AC_/* $VF was: spr╼¬ */()) { String s1 = (String)__recoveredObject26;
            sprfaa a;
            if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s1), sprfaa.class)) != null) {
               sprzja.spr_u233C__u2122_/* $VF was: spr⌼™ */(s1, a.spr_u2506__u2122_/* $VF was: spr┆™ */().spr_u2544__u00B6_/* $VF was: spr╄¶ */());
            }
         }
      }
   }

   public boolean spr_u3027__u25D1_/* $VF was: spr〧◑ */() {
      return this.spr_u203C_;
   }

   public void spr_u322C__u20DD__u25A1_/* $VF was: spr㈬⃝□ */(sprfaa sprfaa) {
      if (this.spr_u2026_ != null) {
         for (Object __recoveredObject41 : this.spr_u2026_.spr_u257C__u00AC_/* $VF was: spr╼¬ */()) { String s = (String)__recoveredObject41;
            sprfaa sprfaax;
            if ((sprfaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s), sprfaa.class)) != null) {
               sprfaax.spr_u2506__u2122_/* $VF was: spr┆™ */().spr_u322C__u20DD__u25A1_/* $VF was: spr㈬⃝□ */(sprfaax);
            } else {
               sprmea ax;
               if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s), sprmea.class)) != null) {
                  Iterator iterator = ax.iterator();

                  while (iterator.hasNext()) {
                     sprfaa axx;
                     if ((axx = (sprfaa)iterator.next()) != null) {
                        axx.spr_u2506__u2122_/* $VF was: spr┆™ */().spr_u322C__u20DD__u25A1_/* $VF was: spr㈬⃝□ */(axx);
                     }
                  }
               }
            }
         }
      }

      Iterator iterator1;
      if (this.spr_u2031_ != null) {
         for (Iterator iterator2 = iterator1 = this.spr_u2031_.spr_u257C__u00AC_/* $VF was: spr╼¬ */().iterator(); iterator2.hasNext(); iterator2 = iterator1) {
            String s1 = (String)iterator1.next();
            int i = -1;
            if (this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s1) != null && this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s1) instanceof Integer) {
               i = (Integer)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s1);
            }

            sprfaa.spr_u251B__u2122_/* $VF was: spr┛™ */(s1, i);
         }
      }

      this.spr_u222D_/* $VF was: spr∭ */();
   }

   public int spr_u2544__u00B6_/* $VF was: spr╄¶ */() {
      return this.spr_u201D_;
   }

   public void spr_u2590__u25D1_/* $VF was: spr▐◑ */(String s, Object object) {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprtyo();
      }

      this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, object);
   }

   public boolean spr_u2587__u25D1_(com.spire.presentation.packages.sprqja arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprqja)(arg0)).spr_u2586__u2122_();
      if (recoveredValue0 != 1) {
         return ((0 & 1) != 0);
      } else {
         java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprqja)(arg0)).spr_u2584__u2122_();
         java.lang.String recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprtyo recoveredValue3 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2026_;
         if (recoveredValue3 == null) {
            com.spire.presentation.packages.sprtyo recoveredValue4 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2031_;
            if (recoveredValue4 == null) {
               return ((0 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprtyo recoveredValue5 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2031_;
               boolean recoveredValue6 = ((com.spire.presentation.packages.sprtyo)(recoveredValue5)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue2));
               if (!((recoveredValue6 ? 1 : 0) == 0)) {
                  java.lang.String recoveredValue7 = "ref";
                  java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprqja)(arg0)).spr_u215B__u2122_((java.lang.String)(recoveredValue7));
                  java.lang.String recoveredValue9 = recoveredValue8;
                  if (recoveredValue8 != null) {
                     com.spire.presentation.packages.sprtyo recoveredValue10 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2031_;
                     java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprqja)(arg0)).spr_u2584__u2122_();
                     int recoveredValue12 = com.spire.presentation.packages.spruwga.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue9));
                     java.lang.Integer recoveredValue13 = java.lang.Integer.valueOf((int)(recoveredValue12));
                     ((com.spire.presentation.packages.sprtyo)(recoveredValue10)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue11), (java.lang.Object)(recoveredValue13));
                     return ((0 & 1) != 0);
                  } else {
                     com.spire.presentation.packages.sprtyo recoveredValue14 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2031_;
                     java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprqja)(arg0)).spr_u2584__u2122_();
                     java.lang.Integer recoveredValue16 = java.lang.Integer.valueOf((int)(-1));
                     ((com.spire.presentation.packages.sprtyo)(recoveredValue14)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue15), (java.lang.Object)(recoveredValue16));
                     return ((0 & 1) != 0);
                  }
               }
               return ((0 & 1) != 0);
            }
         } else {
            com.spire.presentation.packages.sprtyo recoveredValue17 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2026_;
            boolean recoveredValue18 = ((com.spire.presentation.packages.sprtyo)(recoveredValue17)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue2));
            if ((recoveredValue18 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprtyo recoveredValue19 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2031_;
               if (recoveredValue19 == null) {
                  return ((0 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprtyo recoveredValue20 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2031_;
                  boolean recoveredValue21 = ((com.spire.presentation.packages.sprtyo)(recoveredValue20)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue2));
                  if (!((recoveredValue21 ? 1 : 0) == 0)) {
                     java.lang.String recoveredValue22 = "ref";
                     java.lang.String recoveredValue23 = ((com.spire.presentation.packages.sprqja)(arg0)).spr_u215B__u2122_((java.lang.String)(recoveredValue22));
                     java.lang.String recoveredValue24 = recoveredValue23;
                     if (recoveredValue23 != null) {
                        com.spire.presentation.packages.sprtyo recoveredValue25 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2031_;
                        java.lang.String recoveredValue26 = ((com.spire.presentation.packages.sprqja)(arg0)).spr_u2584__u2122_();
                        int recoveredValue27 = com.spire.presentation.packages.spruwga.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue24));
                        java.lang.Integer recoveredValue28 = java.lang.Integer.valueOf((int)(recoveredValue27));
                        ((com.spire.presentation.packages.sprtyo)(recoveredValue25)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue26), (java.lang.Object)(recoveredValue28));
                        return ((0 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprtyo recoveredValue29 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2031_;
                        java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprqja)(arg0)).spr_u2584__u2122_();
                        java.lang.Integer recoveredValue31 = java.lang.Integer.valueOf((int)(-1));
                        ((com.spire.presentation.packages.sprtyo)(recoveredValue29)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue30), (java.lang.Object)(recoveredValue31));
                        return ((0 & 1) != 0);
                     }
                  }
                  return ((0 & 1) != 0);
               }
            } else {
               com.spire.presentation.packages.sprtyo recoveredValue32 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2026_;
               java.lang.Object recoveredValue33 = ((com.spire.presentation.packages.sprtyo)(recoveredValue32)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue2));
               java.lang.Object recoveredValue34 = recoveredValue33;
               if (!(recoveredValue33 == null)) {
                  java.lang.Class recoveredValue35 = com.spire.presentation.packages.sprkka.class;
                  java.lang.Object recoveredValue36 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue34), (java.lang.Class)(recoveredValue35));
                  com.spire.presentation.packages.sprkka recoveredValue37 = (com.spire.presentation.packages.sprkka)((java.lang.Object)(recoveredValue36));
                  com.spire.presentation.packages.sprkka recoveredValue38 = recoveredValue37;
                  if (recoveredValue37 == null) {
                     boolean recoveredValue39 = ((com.spire.presentation.packages.sprqja)(arg0)).spr_u252B__u2122_((java.lang.Object)(recoveredValue34));
                     return recoveredValue39;
                  } else {
                     com.spire.presentation.packages.sprfaa recoveredValue40 = ((com.spire.presentation.packages.sprkka)(recoveredValue38)).spr_u2102__u2122_((com.spire.presentation.packages.sprqja)(arg0));
                     com.spire.presentation.packages.sprfaa recoveredValue41 = recoveredValue40;
                     com.spire.presentation.packages.sprtyo recoveredValue42 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2026_;
                     ((com.spire.presentation.packages.sprtyo)(recoveredValue42)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue2), (java.lang.Object)(recoveredValue41));
                     boolean recoveredValue43 = ((com.spire.presentation.packages.sprqja)(arg0)).spr_u252B__u2122_((java.lang.Object)(recoveredValue41));
                     return recoveredValue43;
                  }
               }
               com.spire.presentation.packages.sprtyo recoveredValue44 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2031_;
               if (recoveredValue44 == null) {
                  return ((0 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprtyo recoveredValue45 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2031_;
                  boolean recoveredValue46 = ((com.spire.presentation.packages.sprtyo)(recoveredValue45)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue2));
                  if (!((recoveredValue46 ? 1 : 0) == 0)) {
                     java.lang.String recoveredValue47 = "ref";
                     java.lang.String recoveredValue48 = ((com.spire.presentation.packages.sprqja)(arg0)).spr_u215B__u2122_((java.lang.String)(recoveredValue47));
                     java.lang.String recoveredValue49 = recoveredValue48;
                     if (recoveredValue48 != null) {
                        com.spire.presentation.packages.sprtyo recoveredValue50 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2031_;
                        java.lang.String recoveredValue51 = ((com.spire.presentation.packages.sprqja)(arg0)).spr_u2584__u2122_();
                        int recoveredValue52 = com.spire.presentation.packages.spruwga.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue49));
                        java.lang.Integer recoveredValue53 = java.lang.Integer.valueOf((int)(recoveredValue52));
                        ((com.spire.presentation.packages.sprtyo)(recoveredValue50)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue51), (java.lang.Object)(recoveredValue53));
                        return ((0 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprtyo recoveredValue54 = ((com.spire.presentation.packages.sprbwz)(this)).spr_u2031_;
                        java.lang.String recoveredValue55 = ((com.spire.presentation.packages.sprqja)(arg0)).spr_u2584__u2122_();
                        java.lang.Integer recoveredValue56 = java.lang.Integer.valueOf((int)(-1));
                        ((com.spire.presentation.packages.sprtyo)(recoveredValue54)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue55), (java.lang.Object)(recoveredValue56));
                        return ((0 & 1) != 0);
                     }
                  }
                  return ((0 & 1) != 0);
               }
            }
         }
      }
   }

   public sprbwz() {
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
      this.spr_u2020_ = true;
      this.spr_u203C_ = false;
      this.spr_u2018_ = false;
   }

   public boolean spr_u233A__u25D1_/* $VF was: spr⌺◑ */() {
      return this.spr_u2020_;
   }

   public void spr_u2154__u25D1_/* $VF was: spr⅔◑ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public void spr_u25A2__u25D1_/* $VF was: spr▢◑ */(boolean i) {
      if (i != this.spr_u2020_) {
         if (i) {
            this.spr_u222D_/* $VF was: spr∭ */();
            return;
         }

         this.spr_u2020_ = false;
      }
   }

   public void spr_u2440__u25D1_/* $VF was: spr⑀◑ */() {
      if (this.spr_u2026_ != null) {
         for (Object __recoveredObject146 : this.spr_u2026_.spr_u257C__u00AC_/* $VF was: spr╼¬ */()) { String s = (String)__recoveredObject146;
            sprfaa a;
            if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s), sprfaa.class)) != null) {
               a.spr_u2506__u2122_/* $VF was: spr┆™ */().spr_u25A2__u25D1_/* $VF was: spr▢◑ */(true);
               a.spr_u2506__u2122_/* $VF was: spr┆™ */().spr_u2440__u25D1_/* $VF was: spr⑀◑ */();
            } else {
               sprmea ax;
               if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s), sprmea.class)) != null) {
                  int i = 0;
                  Iterator iterator = ax.iterator();

                  while (iterator.hasNext()) {
                     sprfaa axx;
                     if ((axx = (sprfaa)iterator.next()) != null) {
                        axx.spr_u2506__u2122_/* $VF was: spr┆™ */().spr_u25A2__u25D1_/* $VF was: spr▢◑ */(true);
                        axx.spr_u2506__u2122_/* $VF was: spr┆™ */().spr_u203B__u00B6_/* $VF was: spr※¶ */(i++);
                        axx.spr_u2506__u2122_/* $VF was: spr┆™ */().spr_u2440__u25D1_/* $VF was: spr⑀◑ */();
                     }
                  }
               }
            }
         }
      }
   }

   public void spr_u2593__u25D1_/* $VF was: spr▓◑ */(String s, Object object) {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new sprtyo();
      }

      this.spr_u2026_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, object);
   }

   public boolean spr_u2021__u25D1_/* $VF was: spr‡◑ */() {
      return this.spr_u2018_;
   }

   public void spr_u2122__u25D0_/* $VF was: spr™◐ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public void spr_u203B__u00B6_/* $VF was: spr※¶ */(int i) {
      this.spr_u201D_ = i;
   }

   private void spr_u222D_() {
      if (this.spr_u2026_ != null) {
         this.spr_u2026_.clear();
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.clear();
      }

      this.spr_u2020_ = true;
   }
}
