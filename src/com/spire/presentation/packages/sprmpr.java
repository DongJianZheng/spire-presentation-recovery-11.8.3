package com.spire.presentation.packages;

import java.util.Iterator;

public class sprmpr {
   private sprgpr spr_u2018_;
   private sprmpr spr_u2020_;
   private sprair spr_u2026_;
   private sproor spr_u203C_;
   private sprgpr spr_u201D_;
   private sprgpr spr_u2031_;

   public boolean spr_u2547__u253D_/* $VF was: spr╇┽ */() {
      if (this.spr_u2020_ == null) {
         return true;
      } else {
         return this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size() == 0
            ? false
            : this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size() - 1) == this;
      }
   }

   public sprmpr spr_u2542__u253E_/* $VF was: spr╂┾ */() {
      if (this.spr_u2583_/* $VF was: spr▃ */() == sprclr.spr_u2031_) {
         return this;
      } else if (this.spr_u2583_/* $VF was: spr▃ */() == sprclr.spr_u00B6_) {
         return this.spr_u222F__u2026_/* $VF was: spr∯… */();
      } else {
         return this.spr_u2583_/* $VF was: spr▃ */() == sprclr.spr_u201D_ ? this.spr_u2551__u253E_/* $VF was: spr║┾ */() : null;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean spr_u250E__u253E_/* $VF was: spr┎┾ */(sprclr sprclr, sprjkr sprjkr) {
      switch (sprkir.spr_u201D_[sprjkr.ordinal()]) {
         case 1:

            return true;
         case 2:
            if (sprclr == sprclr.spr_u201C_) {
               return true;
            }

            return false;
         case 3:
            if (sprclr == sprclr.spr_u2031_) {
               return true;
            }

            return false;
         case 4:
            if (sprclr != sprclr.spr_u2020_ && sprclr != sprclr.spr_u201C_) {
               return false;
            }

            return true;
         case 5:
            if (sprclr == sprclr.spr_u00B6_) {
               return true;
            }

            return false;
         case 6:
            if (sprclr == sprclr.spr_u201D_) {
               return true;
            }

            return false;
         case 7:
            if (sprclr == sprclr.spr_u203C_) {
               return true;
            }

            return false;
         case 8:
            if (sprclr == sprclr.spr_u2020_) {
               return true;
            }

            return false;
         default:
            return false;
      }
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u2026_.spr_u00A9__u253F_/* $VF was: spr©┿ */() != null ? this.spr_u2026_.spr_u00A9__u253F_/* $VF was: spr©┿ */().spr_u2531__u3180_/* $VF was: spr┱ㆀ */() : "";
   }

   public void spr_u2503__u253E_/* $VF was: spr┃┾ */(sprgpr sprgpr) {
      this.spr_u2031_ = sprgpr;
   }

   public void spr_u253F__u253E_/* $VF was: spr┿┾ */(sprvor sprvor) {
      int a;
      for (int j = a = 0; j < this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size(); j = ++a) {
         sprmpr ax;
         if ((ax = (sprmpr)this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a)).spr_u2583_/* $VF was: spr▃ */() == sprclr.spr_u2020_ || ax.spr_u2583_/* $VF was: spr▃ */() == sprclr.spr_u201C_) {
            sprmpr sprmprx = (sprmpr)this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a - 1);
            sprmpr sprmprx__local101_20 = (sprmpr)this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a + 1);
            sprkkr axx = new sprkkr(sprvgr.spr_u201C_, sprmprx__local101_20.spr_u2026_.spr_u2595__u253F_/* $VF was: spr▕┿ */());
            axx.spr_u222E__u253F_/* $VF was: spr∮┿ */(this.spr_u2026_, sprvor);
            axx.spr_u2326__u2540_/* $VF was: spr⌦╀ */(ax.spr_u2026_, sprvor);
            axx.spr_u250A__u253F_/* $VF was: spr┊┿ */(sprmprx__local101_20.spr_u2026_);
            axx.spr_u2554__u253F_/* $VF was: spr╔┿ */(sprmprx__local101_20.spr_u2026_);
            sprvor.spr_u2122__u253F_/* $VF was: spr™┿ */(axx);
            if (ax.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size() > 0) {
               ax.spr_u253F__u253E_/* $VF was: spr┿┾ */(sprvor);
            }
         }
      }
   }

   public sprmpr spr_u2551__u253E_/* $VF was: spr║┾ */() {
      int a;
      if (this.spr_u2020_ != null) {
         for (int j = a = 0; j < this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size(); j = ++a) {
            if (a != 0 && this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a) == this) {
               return (sprmpr)this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a - 1);
            }
         }
      }

      return null;
   }

   public void spr_u215D__u253D_/* $VF was: spr⅝┽ */(sprtgr sprtgr) {
      int i = 0;
      Iterator iterator = sprtgr.iterator();

      while (iterator.hasNext()) {
         if ((sprair)iterator.next() == this.spr_u2026_) {
            i = 1;
         }
      }

      if (i == 0) {
         sprtgr.spr_u2522__u253F_/* $VF was: spr┢┿ */(this.spr_u2026_);
      }

      Iterator iterator1 = iterator = this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

      while (iterator1.hasNext()) {
         sprmpr a = (sprmpr)iterator.next();
         iterator1 = iterator;
         a.spr_u215D__u253D_/* $VF was: spr⅝┽ */(sprtgr);
      }
   }

   public sprgpr spr_u2243__u253E_/* $VF was: spr≃┾ */() {
      return this.spr_u2018_;
   }

   public sprair spr_u25D0__u253C_/* $VF was: spr◐┼ */() {
      return this.spr_u2026_;
   }

   public int spr_u2587__u253E_/* $VF was: spr▇┾ */() {
      if (this.spr_u2020_ == null) {
         return 1;
      }

      int i = 0;

      int a;
      for (int k = a = this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size() - 1; k >= 0; k = --a) {
         sprmpr ax;
         if ((ax = (sprmpr)this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a)).spr_u2583_/* $VF was: spr▃ */() == this.spr_u2583_/* $VF was: spr▃ */()) {
            i++;
         }

         if (ax == this) {
            return i;
         }
      }

      throw new IllegalStateException(
         sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "B\u0018}\u0017g\u001foVx\u0002j\u0002nVd\u0010+\u0018d\u0012nX+8d\u0012nVj\u0004nVe\u0019\u007fVj\u0002\u007f\u0017h\u001en\u0012+\u0002dV{\u0017y\u0013e\u0002"
         )
      );
   }

   public sproor spr_u21C7__u2018_/* $VF was: spr⇇‘ */() {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new sproor();
      }

      return this.spr_u203C_;
   }

   public sprmpr(sprmpr sprmpr, sprair sprair) {
      this.spr_u2020_ = sprmpr;
      this.spr_u2026_ = sprair;
      sprzmr a;
      sprzmr sprzmrx = a = this.spr_u2026_.spr_u201C__u2540_/* $VF was: spr“╀ */();
      double ax = sprzmrx.spr_u201C_;
      double axx = sprzmrx.spr_u2026_;
      sprgpr sprgpr = new sprgpr();
      double d2;
      double d3;
      if (ax != 0.0) {
         d2 = ax / 100000.0;
         d3 = axx;
      } else {
         d2 = 1.0;
         d3 = axx;
      }

      sprgpr = new sprgpr(d2, d3 != 0.0 ? axx / 100000.0 : 1.0);
      this.spr_u2031_ = sprgpr;
      this.spr_u2018_ = new sprgpr(a.spr_u222E_ / 100000.0, a.spr_u2046_ / 100000.0);
      this.spr_u201D_ = new sprgpr(a.spr_uFEFF__u2014_ / 100000.0, a.spr_u00AC_ / 100000.0);
   }

   public sprmpr spr_u2540__u253E_/* $VF was: spr╀┾ */() {
      if (this.spr_u2583_/* $VF was: spr▃ */() == sprclr.spr_u2031_) {
         return this;
      }

      if (this.spr_u2583_/* $VF was: spr▃ */() == sprclr.spr_u00B6_) {
         return this.spr_u215A__u2506_/* $VF was: spr⅚┆ */();
      }

      int a;
      if (this.spr_u2583_/* $VF was: spr▃ */() == sprclr.spr_u201D_ && this.spr_u2020_ != null) {
         for (int j = a = 0; j < this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size(); j = ++a) {
            if (a != this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size() - 1 && this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a) == this) {
               if (this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size() > a + 2) {
                  return (sprmpr)this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a + 2);
               }
               break;
            }
         }
      }

      return null;
   }

   public sprclr spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2026_.spr_u00A9_;
   }

   public boolean spr_u215B__u06E9_/* $VF was: spr⅛۩ */() {
      if (this.spr_u2020_ == null) {
         return true;
      } else {
         return this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size() == 0 ? false : this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(0) == this;
      }
   }

   public sprgpr spr_u2592__u253D_/* $VF was: spr▒┽ */() {
      return this.spr_u2031_;
   }

   public sprmpr spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u2020_;
   }

   public int spr_u21A1__u253E_/* $VF was: spr↡┾ */() {
      if (this.spr_u2020_ == null) {
         return 1;
      }

      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size(); k = ++a) {
         sprmpr ax;
         if ((ax = (sprmpr)this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a)).spr_u2583_/* $VF was: spr▃ */() == this.spr_u2583_/* $VF was: spr▃ */()) {
            i++;
         }

         if (ax == this) {
            return i;
         }
      }

      throw new IllegalStateException(
         sprmqfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "5h\ng\u0010o\u0018&\u000fr\u001dr\u0019&\u0013`\\h\u0013b\u0019(\\H\u0013b\u0019&\u001dt\u0019&\u0012i\b&\u001dr\bg\u001fn\u0019b\\r\u0013&\fg\u000ec\u0012r"
         )
      );
   }

   public int spr_u203C__u2508_/* $VF was: spr‼┈ */() {
      if (this.spr_u2020_ == null) {
         return 0;
      }

      sprmpr sprmpr = this.spr_u2020_;
      int i = 1;

      for (sprmpr sprmprx = sprmpr; sprmprx.spr_u2020_ != null; sprmprx = sprmpr) {
         i++;
         sprmpr = sprmpr.spr_u2020_;
      }

      return i;
   }

   public sprmpr(sprmpr sprmpr, sprckr sprckr) {
      this(sprmpr, sprckr.spr_u203B_);
      if (sprmpr != null && sprckr.spr_u201D_.spr_u2031_ != null) {
         sprmpr.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().add(new sprmpr(sprmpr, sprckr.spr_u201D_.spr_u2031_));
         sprmpr.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().add(this);
      }

      Iterator a;
      for (Iterator iterator1 = a = sprckr.getChildNodes().iterator(); iterator1.hasNext(); iterator1 = a) {
         sprckr sprckrx = (sprckr)a.next();
         new sprmpr(this, sprckrx);
      }

      if (sprmpr != null && sprckr.spr_u201D_.spr_u2031_ != null) {
         sprmpr.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().add(new sprmpr(sprmpr, sprckr.spr_u00AE_.spr_u2031_));
      }
   }

   public sprmpr spr_u215A__u2506_/* $VF was: spr⅚┆ */() {
      int a;
      if (this.spr_u2020_ != null) {
         for (int j = a = 0; j < this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size(); j = ++a) {
            if (a != this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size() - 1 && this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a) == this) {
               return (sprmpr)this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a + 1);
            }
         }
      }

      return null;
   }

   public com.spire.presentation.packages.sproor spr_u222B__u253E_(com.spire.presentation.packages.sprlar arg0, boolean arg1) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = ((com.spire.presentation.packages.sprlar)(arg0)).spr_u322B__u20E1__u253B_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).size();
      if (recoveredValue1 <= 0) {
         com.spire.presentation.packages.sproor recoveredValue3 = new com.spire.presentation.packages.sproor();
         return (com.spire.presentation.packages.sproor)(recoveredValue3);
      } else {
         com.spire.presentation.packages.sproor recoveredValue4 = this.spr_u2018__u253E_((com.spire.presentation.packages.sprlar)(arg0), (int)(0), (boolean)(arg1));
         return (com.spire.presentation.packages.sproor)(recoveredValue4);
      }
   }

   public int spr_u25A6_/* $VF was: spr▦ */() {
      if (this.spr_u2020_ == null) {
         return 1;
      }

      int a;
      for (int j = a = 0; j < this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size(); j = ++a) {
         if (this.spr_u2020_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a) == this) {
            return a + 1;
         }
      }

      throw new IllegalStateException(
         sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "B\u0018}\u0017g\u001foVx\u0002j\u0002nVd\u0010+\u0018d\u0012nX+8d\u0012nVj\u0004nVe\u0019\u007fVj\u0002\u007f\u0017h\u001en\u0012+\u0002dV{\u0017y\u0013e\u0002"
         )
      );
   }

   public String spr_u2557__u253D_/* $VF was: spr╗┽ */() {
      return this.spr_u2026_.spr_u2557__u253D_/* $VF was: spr╗┽ */();
   }

   public sprgpr spr_u322F__u20E0__u253D_/* $VF was: spr㈯⃠┽ */() {
      return this.spr_u201D_;
   }

   private com.spire.presentation.packages.sproor spr_u2018__u253E_(com.spire.presentation.packages.sprlar arg0, int arg1, boolean arg2) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = ((com.spire.presentation.packages.sprlar)(arg0)).spr_u215F__u253A_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).size();
      int recoveredValue11;
      joinrecoveredValue2: {
if (recoveredValue1 <= 0) {
         com.spire.presentation.packages.sprjkr recoveredValue3 = com.spire.presentation.packages.sprjkr.spr_u2031_;
         int recoveredValue4 = ((com.spire.presentation.packages.sprjkr)(recoveredValue3)).spr_u2540_();
         recoveredValue11 = (int)(recoveredValue4);
         break joinrecoveredValue2;
      } else {
         com.spire.presentation.packages.sprvrx recoveredValue6 = ((com.spire.presentation.packages.sprlar)(arg0)).spr_u215F__u253A_();
         java.lang.Object recoveredValue7 = ((com.spire.presentation.packages.sprvrx)(recoveredValue6)).get((int)(arg1));
         java.lang.Integer recoveredValue8 = (java.lang.Integer)((java.lang.Object)(recoveredValue7));
         int recoveredValue9 = ((java.lang.Integer)(recoveredValue8)).intValue();
         recoveredValue11 = (int)(recoveredValue9);
         break joinrecoveredValue2;
      }
      }
      java.lang.Integer recoveredValue12 = java.lang.Integer.valueOf((int)(recoveredValue11));
      java.lang.Integer recoveredValue13 = recoveredValue12;
      java.lang.String recoveredValue14 = ((java.lang.Object)(recoveredValue12)).toString();
      int recoveredValue15 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue14));
      com.spire.presentation.packages.sprjkr recoveredValue16 = com.spire.presentation.packages.sprjkr.spr_u2018_;
      int recoveredValue17 = ((com.spire.presentation.packages.sprjkr)(recoveredValue16)).spr_u2540_();
      java.lang.Object recoveredValue23;
      joinrecoveredValue18: {
if (recoveredValue15 != recoveredValue17) {
         recoveredValue23 = (java.lang.Object)(recoveredValue13);
         break joinrecoveredValue18;
      } else {
         com.spire.presentation.packages.sprjkr recoveredValue20 = com.spire.presentation.packages.sprjkr.spr_u2031_;
         com.spire.presentation.packages.sprjkr recoveredValue21 = recoveredValue20;
         recoveredValue23 = (java.lang.Object)(recoveredValue21);
         break joinrecoveredValue18;
      }
      }
      com.spire.presentation.packages.sprvrx recoveredValue24 = ((com.spire.presentation.packages.sprlar)(arg0)).spr_u25A8__u253A_();
      int recoveredValue25 = ((com.spire.presentation.packages.sprvrx)(recoveredValue24)).size();
      int recoveredValue33;
      joinrecoveredValue26: {
if (recoveredValue25 <= arg1) {
         recoveredValue33 = (int)(2147483647);
         break joinrecoveredValue26;
      } else {
         com.spire.presentation.packages.sprvrx recoveredValue28 = ((com.spire.presentation.packages.sprlar)(arg0)).spr_u25A8__u253A_();
         java.lang.Object recoveredValue29 = ((com.spire.presentation.packages.sprvrx)(recoveredValue28)).get((int)(arg1));
         java.lang.Integer recoveredValue30 = (java.lang.Integer)((java.lang.Object)(recoveredValue29));
         int recoveredValue31 = ((java.lang.Integer)(recoveredValue30)).intValue();
         recoveredValue33 = (int)(recoveredValue31);
         break joinrecoveredValue26;
      }
      }
      int recoveredValue34 = recoveredValue33;
      com.spire.presentation.packages.sprvrx recoveredValue35 = ((com.spire.presentation.packages.sprlar)(arg0)).spr_u2503__u253B_();
      int recoveredValue36 = ((com.spire.presentation.packages.sprvrx)(recoveredValue35)).size();
      int recoveredValue44;
      joinrecoveredValue37: {
if (recoveredValue36 <= arg1) {
         recoveredValue44 = (int)(1);
         break joinrecoveredValue37;
      } else {
         com.spire.presentation.packages.sprvrx recoveredValue39 = ((com.spire.presentation.packages.sprlar)(arg0)).spr_u2503__u253B_();
         java.lang.Object recoveredValue40 = ((com.spire.presentation.packages.sprvrx)(recoveredValue39)).get((int)(arg1));
         java.lang.Integer recoveredValue41 = (java.lang.Integer)((java.lang.Object)(recoveredValue40));
         int recoveredValue42 = ((java.lang.Integer)(recoveredValue41)).intValue();
         recoveredValue44 = (int)(recoveredValue42);
         break joinrecoveredValue37;
      }
      }
      int recoveredValue45 = recoveredValue44;
      com.spire.presentation.packages.sprvrx recoveredValue46 = ((com.spire.presentation.packages.sprlar)(arg0)).spr_u322C__u20DD__u253A_();
      int recoveredValue47 = ((com.spire.presentation.packages.sprvrx)(recoveredValue46)).size();
      int recoveredValue55;
      joinrecoveredValue48: {
if (recoveredValue47 <= arg1) {
         recoveredValue55 = (int)(1);
         break joinrecoveredValue48;
      } else {
         com.spire.presentation.packages.sprvrx recoveredValue50 = ((com.spire.presentation.packages.sprlar)(arg0)).spr_u322C__u20DD__u253A_();
         java.lang.Object recoveredValue51 = ((com.spire.presentation.packages.sprvrx)(recoveredValue50)).get((int)(arg1));
         java.lang.Integer recoveredValue52 = (java.lang.Integer)((java.lang.Object)(recoveredValue51));
         int recoveredValue53 = ((java.lang.Integer)(recoveredValue52)).intValue();
         recoveredValue55 = (int)(recoveredValue53);
         break joinrecoveredValue48;
      }
      }
      int recoveredValue56 = recoveredValue55;
      com.spire.presentation.packages.sprvrx recoveredValue57 = ((com.spire.presentation.packages.sprlar)(arg0)).spr_u2102__u253A_();
      int recoveredValue58 = ((com.spire.presentation.packages.sprvrx)(recoveredValue57)).size();
      int recoveredValue69;
      joinrecoveredValue59: {
if (recoveredValue58 <= arg1) {
         recoveredValue69 = (int)((arg2 ? 1 : 0));
         break joinrecoveredValue59;
      } else {
         com.spire.presentation.packages.sprvrx recoveredValue61 = ((com.spire.presentation.packages.sprlar)(arg0)).spr_u2102__u253A_();
         java.lang.Object recoveredValue62 = ((com.spire.presentation.packages.sprvrx)(recoveredValue61)).get((int)(arg1));
         java.lang.Boolean recoveredValue63 = (java.lang.Boolean)((java.lang.Object)(recoveredValue62));
         java.lang.String recoveredValue64 = ((java.lang.Boolean)(recoveredValue63)).toString();
         boolean recoveredValue65 = java.lang.Boolean.getBoolean((java.lang.String)(recoveredValue64));
         if ((recoveredValue65 ? 1 : 0) == 0) {
            recoveredValue69 = (int)(0);
            break joinrecoveredValue59;
         } else {
            if ((arg2 ? 1 : 0) == 0) {
               recoveredValue69 = (int)(0);
               break joinrecoveredValue59;
            } else {
               recoveredValue69 = (int)(1);
               break joinrecoveredValue59;
            }
         }
      }
      }
      int recoveredValue70 = recoveredValue69;
      com.spire.presentation.packages.sprvrx recoveredValue71 = ((com.spire.presentation.packages.sprlar)(arg0)).spr_u322B__u20E1__u253B_();
      java.lang.Object recoveredValue72 = ((com.spire.presentation.packages.sprvrx)(recoveredValue71)).get((int)(arg1));
      java.lang.Integer recoveredValue73 = (java.lang.Integer)((java.lang.Object)(recoveredValue72));
      int recoveredValue74 = ((java.lang.Integer)(recoveredValue73)).intValue();
      long recoveredValue75 = (long)(recoveredValue74);
      com.spire.presentation.packages.sprojr recoveredValue76 = com.spire.presentation.packages.sprojr.spr_u2535__u2540_((long)(recoveredValue75));
      java.lang.String recoveredValue77 = ((java.lang.Object)(recoveredValue23)).toString();
      int recoveredValue78 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue77));
      long recoveredValue79 = (long)(recoveredValue78);
      com.spire.presentation.packages.sprjkr recoveredValue80 = com.spire.presentation.packages.sprjkr.spr_u2524__u253F_((long)(recoveredValue79));
      com.spire.presentation.packages.sproor recoveredValue81 = this.spr_u2586__u253E_((com.spire.presentation.packages.sprojr)(recoveredValue76), (com.spire.presentation.packages.sprjkr)(recoveredValue80), (int)(recoveredValue34), (int)(recoveredValue45), (int)(recoveredValue56), (boolean)(((recoveredValue70 & 1) != 0)));
      com.spire.presentation.packages.sproor recoveredValue82 = recoveredValue81;
      int recoveredValue83 = (arg1 + 1);
      com.spire.presentation.packages.sprvrx recoveredValue84 = ((com.spire.presentation.packages.sprlar)(arg0)).spr_u322B__u20E1__u253B_();
      int recoveredValue85 = ((com.spire.presentation.packages.sprvrx)(recoveredValue84)).size();
      if (!(recoveredValue83 != recoveredValue85)) {
         return (com.spire.presentation.packages.sproor)(recoveredValue82);
      }
      com.spire.presentation.packages.sproor recoveredValue87 = new com.spire.presentation.packages.sproor();
      com.spire.presentation.packages.sproor recoveredValue88 = recoveredValue87;
      java.util.Iterator recoveredValue89 = ((java.lang.Iterable)(recoveredValue82)).iterator();
      java.util.Iterator recoveredValue90 = recoveredValue89;
      java.util.Iterator recoveredValue91 = (java.util.Iterator)(recoveredValue89);
      looprecoveredValue92: while (true) {
         boolean recoveredValue93 = ((java.util.Iterator)(recoveredValue91)).hasNext();
         if ((recoveredValue93 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.sproor)(recoveredValue88);
         } else {
            java.lang.Object recoveredValue94 = ((java.util.Iterator)(recoveredValue90)).next();
            com.spire.presentation.packages.sprmpr recoveredValue95 = (com.spire.presentation.packages.sprmpr)((java.lang.Object)(recoveredValue94));
            com.spire.presentation.packages.sprmpr recoveredValue96 = recoveredValue95;
            int recoveredValue97 = (arg1 + 1);
            com.spire.presentation.packages.sproor recoveredValue98 = recoveredValue96.spr_u2018__u253E_((com.spire.presentation.packages.sprlar)(arg0), (int)(recoveredValue97), (boolean)(arg2));
            boolean recoveredValue99 = ((com.spire.presentation.packages.sproor)(recoveredValue88)).addAll((java.util.Collection)(recoveredValue98));
            java.util.Iterator recoveredValue100 = (java.util.Iterator)(recoveredValue90);
            recoveredValue91 = recoveredValue100;
            continue looprecoveredValue92;
         }
      }
   }

   private void spr_u2579__u253D_(com.spire.presentation.packages.sproor arg0, com.spire.presentation.packages.sprjkr arg1, boolean arg2) {
      com.spire.presentation.packages.sprclr recoveredValue0 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2583_();
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u250E__u253E_((com.spire.presentation.packages.sprclr)(recoveredValue0), (com.spire.presentation.packages.sprjkr)(arg1));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         this.spr_u2518__u253E_((com.spire.presentation.packages.sproor)(arg0), (com.spire.presentation.packages.sprjkr)(arg1), (boolean)(arg2));
         return;
      } else {
         boolean recoveredValue2 = ((com.spire.presentation.packages.sproor)(arg0)).add((java.lang.Object)(this));
         this.spr_u2518__u253E_((com.spire.presentation.packages.sproor)(arg0), (com.spire.presentation.packages.sprjkr)(arg1), (boolean)(arg2));
         return;
      }
   }

   private void spr_u2538__u253E_(com.spire.presentation.packages.sproor arg0, com.spire.presentation.packages.sprjkr arg1) {
      com.spire.presentation.packages.sprclr recoveredValue0 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2583_();
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u250E__u253E_((com.spire.presentation.packages.sprclr)(recoveredValue0), (com.spire.presentation.packages.sprjkr)(arg1));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         return;
      } else {
         boolean recoveredValue2 = ((com.spire.presentation.packages.sproor)(arg0)).add((java.lang.Object)(this));
         this.spr_u322D__u20DF__u253D_((com.spire.presentation.packages.sproor)(arg0), (com.spire.presentation.packages.sprjkr)(arg1));
         return;
      }
   }

   private boolean spr_u2122__u253D_(com.spire.presentation.packages.sprmpr arg0, com.spire.presentation.packages.sprjkr arg1, int arg2, int arg3, boolean arg4) {
      int recoveredValue0 = (arg3 - 1);
      if (arg2 != recoveredValue0) {
         int recoveredValue1 = 0;
         com.spire.presentation.packages.sprclr recoveredValue2 = ((com.spire.presentation.packages.sprmpr)(arg0)).spr_u2583_();
         boolean recoveredValue3 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u250E__u253E_((com.spire.presentation.packages.sprclr)(recoveredValue2), (com.spire.presentation.packages.sprjkr)(arg1));
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            if ((arg4 ? 1 : 0) == 0) {
               return ((1 & 1) != 0);
            } else {
               if (!(recoveredValue1 != 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
         }
      } else {
         com.spire.presentation.packages.sprclr recoveredValue4 = ((com.spire.presentation.packages.sprmpr)(arg0)).spr_u2583_();
         com.spire.presentation.packages.sprclr recoveredValue5 = com.spire.presentation.packages.sprclr.spr_u201D_;
         if (((java.lang.Object)(recoveredValue4)) != ((java.lang.Object)(recoveredValue5))) {
            int recoveredValue6 = 0;
            com.spire.presentation.packages.sprclr recoveredValue7 = ((com.spire.presentation.packages.sprmpr)(arg0)).spr_u2583_();
            boolean recoveredValue8 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u250E__u253E_((com.spire.presentation.packages.sprclr)(recoveredValue7), (com.spire.presentation.packages.sprjkr)(arg1));
            if ((recoveredValue8 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               if ((arg4 ? 1 : 0) == 0) {
                  return ((1 & 1) != 0);
               } else {
                  if (!(recoveredValue6 != 0)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            }
         } else {
            int recoveredValue9 = 1;
            com.spire.presentation.packages.sprclr recoveredValue10 = ((com.spire.presentation.packages.sprmpr)(arg0)).spr_u2583_();
            boolean recoveredValue11 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u250E__u253E_((com.spire.presentation.packages.sprclr)(recoveredValue10), (com.spire.presentation.packages.sprjkr)(arg1));
            if ((recoveredValue11 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               if ((arg4 ? 1 : 0) == 0) {
                  return ((1 & 1) != 0);
               } else {
                  if (!(recoveredValue9 != 0)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            }
         }
      }
   }

   private void spr_u2026__u253E_(com.spire.presentation.packages.sproor arg0, com.spire.presentation.packages.sprjkr arg1) {
      com.spire.presentation.packages.sprmpr recoveredValue0 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprmpr recoveredValue1 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
         com.spire.presentation.packages.sprclr recoveredValue2 = ((com.spire.presentation.packages.sprmpr)(recoveredValue1)).spr_u2583_();
         boolean recoveredValue3 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u250E__u253E_((com.spire.presentation.packages.sprclr)(recoveredValue2), (com.spire.presentation.packages.sprjkr)(arg1));
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            com.spire.presentation.packages.sprmpr recoveredValue4 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
            boolean recoveredValue5 = ((com.spire.presentation.packages.sproor)(arg0)).add((java.lang.Object)(recoveredValue4));
            return;
         }
      }
   }

   private void spr_u322D__u20DF__u253D_(com.spire.presentation.packages.sproor arg0, com.spire.presentation.packages.sprjkr arg1) {
      com.spire.presentation.packages.sprmpr recoveredValue0 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
      com.spire.presentation.packages.sprmpr recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprmpr recoveredValue2 = (com.spire.presentation.packages.sprmpr)(recoveredValue1);
      com.spire.presentation.packages.sprmpr recoveredValue3 = (com.spire.presentation.packages.sprmpr)(recoveredValue0);
      looprecoveredValue4: while (true) {
         if (recoveredValue3 == null) {
            return;
         } else {
            com.spire.presentation.packages.sprclr recoveredValue5 = ((com.spire.presentation.packages.sprmpr)(recoveredValue2)).spr_u2583_();
            boolean recoveredValue6 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u250E__u253E_((com.spire.presentation.packages.sprclr)(recoveredValue5), (com.spire.presentation.packages.sprjkr)(arg1));
            joinrecoveredValue7: {
      if ((recoveredValue6 ? 1 : 0) == 0) {
               
               break joinrecoveredValue7;
            } else {
               boolean recoveredValue9 = ((com.spire.presentation.packages.sproor)(arg0)).add((java.lang.Object)(recoveredValue2));
               
               break joinrecoveredValue7;
            }
            }
            com.spire.presentation.packages.sprmpr recoveredValue11 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
            com.spire.presentation.packages.sprmpr recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprmpr recoveredValue13 = (com.spire.presentation.packages.sprmpr)(recoveredValue12);
            com.spire.presentation.packages.sprmpr recoveredValue14 = (com.spire.presentation.packages.sprmpr)(recoveredValue11);
            recoveredValue2 = recoveredValue13;
            recoveredValue3 = recoveredValue14;
            continue looprecoveredValue4;
         }
      }
   }

   private void spr_u3028__u253D_(com.spire.presentation.packages.sproor arg0, com.spire.presentation.packages.sprjkr arg1, boolean arg2) {
      com.spire.presentation.packages.sprclr recoveredValue0 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2583_();
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u250E__u253E_((com.spire.presentation.packages.sprclr)(recoveredValue0), (com.spire.presentation.packages.sprjkr)(arg1));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         return;
      } else {
         boolean recoveredValue2 = ((com.spire.presentation.packages.sproor)(arg0)).add((java.lang.Object)(this));
         return;
      }
   }

   private void spr_u2553__u253D_(com.spire.presentation.packages.sproor arg0, com.spire.presentation.packages.sprjkr arg1, boolean arg2) {
      com.spire.presentation.packages.sprmpr recoveredValue0 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
      if (recoveredValue0 == null) {
         return;
      } else {
         int recoveredValue1 = 0;
         com.spire.presentation.packages.sprmpr recoveredValue2 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
         com.spire.presentation.packages.sproor recoveredValue3 = ((com.spire.presentation.packages.sprmpr)(recoveredValue2)).spr_u21C7__u2018_();
         java.util.Iterator recoveredValue4 = ((java.lang.Iterable)(recoveredValue3)).iterator();
         java.util.Iterator recoveredValue5 = recoveredValue4;
         int recoveredValue6 = (int)(recoveredValue1);
         looprecoveredValue7: while (true) {
            boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue5)).hasNext();
            if ((recoveredValue8 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue5)).next();
               com.spire.presentation.packages.sprmpr recoveredValue10 = (com.spire.presentation.packages.sprmpr)((java.lang.Object)(recoveredValue9));
               com.spire.presentation.packages.sprmpr recoveredValue11 = recoveredValue10;
               if (recoveredValue6 == 0) {
                  if (((java.lang.Object)(recoveredValue11)) != ((java.lang.Object)(this))) {
                     int recoveredValue12 = (int)(recoveredValue6);
                     recoveredValue6 = recoveredValue12;
                     continue looprecoveredValue7;
                  } else {
                     int recoveredValue13 = 1;
                     int recoveredValue14 = (int)(recoveredValue13);
                     recoveredValue6 = recoveredValue14;
                     continue looprecoveredValue7;
                  }
               } else {
                  recoveredValue11.spr_u2579__u253D_((com.spire.presentation.packages.sproor)(arg0), (com.spire.presentation.packages.sprjkr)(arg1), (boolean)(arg2));
                  int recoveredValue15 = (int)(recoveredValue6);
                  recoveredValue6 = recoveredValue15;
                  continue looprecoveredValue7;
               }
            }
         }
      }
   }

   private void spr_u2581__u253D_(com.spire.presentation.packages.sproor arg0, com.spire.presentation.packages.sprjkr arg1) {
      com.spire.presentation.packages.sproor recoveredValue0 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u21C7__u2018_();
      java.util.Iterator recoveredValue1 = ((java.lang.Iterable)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Iterator)(recoveredValue2)).hasNext();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue5 = ((java.util.Iterator)(recoveredValue2)).next();
            com.spire.presentation.packages.sprmpr recoveredValue6 = (com.spire.presentation.packages.sprmpr)((java.lang.Object)(recoveredValue5));
            com.spire.presentation.packages.sprmpr recoveredValue7 = recoveredValue6;
            com.spire.presentation.packages.sprclr recoveredValue8 = ((com.spire.presentation.packages.sprmpr)(recoveredValue7)).spr_u2583_();
            boolean recoveredValue9 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u250E__u253E_((com.spire.presentation.packages.sprclr)(recoveredValue8), (com.spire.presentation.packages.sprjkr)(arg1));
            if ((recoveredValue9 ? 1 : 0) == 0) {
               continue looprecoveredValue3;
            } else {
               boolean recoveredValue10 = ((com.spire.presentation.packages.sproor)(arg0)).add((java.lang.Object)(recoveredValue7));
               continue looprecoveredValue3;
            }
         }
      }
   }

   private com.spire.presentation.packages.sproor spr_u2586__u253E_(com.spire.presentation.packages.sprojr arg0, com.spire.presentation.packages.sprjkr arg1, int arg2, int arg3, int arg4, boolean arg5) {
      com.spire.presentation.packages.sproor recoveredValue1 = new com.spire.presentation.packages.sproor();
      com.spire.presentation.packages.sproor recoveredValue2 = recoveredValue1;
      int[] recoveredValue3 = com.spire.presentation.packages.sprkir.spr_u2031_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprojr)(arg0)).ordinal();
      int recoveredValue5 = recoveredValue3[recoveredValue4];
      joinrecoveredValue6: {
switch ((int)(recoveredValue5)) {
         case 1: {
         com.spire.presentation.packages.sprmpr recoveredValue7 = (com.spire.presentation.packages.sprmpr)(this);
         looprecoveredValue8: while (true) {
            recoveredValue7.spr_u322D__u20DF__u253D_((com.spire.presentation.packages.sproor)(recoveredValue2), (com.spire.presentation.packages.sprjkr)(arg1));
            
            break joinrecoveredValue6;
         }
         }
         case 2: {
         this.spr_u2538__u253E_((com.spire.presentation.packages.sproor)(recoveredValue2), (com.spire.presentation.packages.sprjkr)(arg1));
         
         break joinrecoveredValue6;
         }
         case 3: {
         this.spr_u2581__u253D_((com.spire.presentation.packages.sproor)(recoveredValue2), (com.spire.presentation.packages.sprjkr)(arg1));
         
         break joinrecoveredValue6;
         }
         case 4: {
         this.spr_u2518__u253E_((com.spire.presentation.packages.sproor)(recoveredValue2), (com.spire.presentation.packages.sprjkr)(arg1), (boolean)(arg5));
         
         break joinrecoveredValue6;
         }
         case 5: {
         this.spr_u2579__u253D_((com.spire.presentation.packages.sproor)(recoveredValue2), (com.spire.presentation.packages.sprjkr)(arg1), (boolean)(arg5));
         
         break joinrecoveredValue6;
         }
         case 6: {
         this.spr_u2553__u253D_((com.spire.presentation.packages.sproor)(recoveredValue2), (com.spire.presentation.packages.sprjkr)(arg1), (boolean)(arg5));
         
         break joinrecoveredValue6;
         }
         case 7: {
         this.spr_u2591__u253D_((com.spire.presentation.packages.sproor)(recoveredValue2), (com.spire.presentation.packages.sprjkr)(arg1), (boolean)(arg5));
         
         break joinrecoveredValue6;
         }
         case 8: {
         this.spr_u2026__u253E_((com.spire.presentation.packages.sproor)(recoveredValue2), (com.spire.presentation.packages.sprjkr)(arg1));
         
         break joinrecoveredValue6;
         }
         case 9: {
         this.spr_u3181__u253D_((com.spire.presentation.packages.sproor)(recoveredValue2), (com.spire.presentation.packages.sprjkr)(arg1), (boolean)(arg5));
         
         break joinrecoveredValue6;
         }
         case 10: {
         this.spr_u2588__u253D_((com.spire.presentation.packages.sproor)(recoveredValue2), (com.spire.presentation.packages.sprjkr)(arg1));
         
         break joinrecoveredValue6;
         }
         case 11: {
         this.spr_u250D__u253E_((com.spire.presentation.packages.sproor)(recoveredValue2), (com.spire.presentation.packages.sprjkr)(arg1));
         
         break joinrecoveredValue6;
         }
         case 12: {
         this.spr_u3028__u253D_((com.spire.presentation.packages.sproor)(recoveredValue2), (com.spire.presentation.packages.sprjkr)(arg1), (boolean)(arg5));
         
         break joinrecoveredValue6;
         }
         case 13: default: {
         
         break joinrecoveredValue6;
         }
      }
      }
      joinrecoveredValue22: {
if (arg2 != 0) {
         
         break joinrecoveredValue22;
      } else {
         if (arg3 != 1) {
            
            break joinrecoveredValue22;
         } else {
            if (!(arg4 != 1)) {
               return (com.spire.presentation.packages.sproor)(recoveredValue2);
            }
            
            break joinrecoveredValue22;
         }
      }
      }
      com.spire.presentation.packages.sproor recoveredValue27 = new com.spire.presentation.packages.sproor();
      com.spire.presentation.packages.sproor recoveredValue28 = recoveredValue27;
      int recoveredValue34;
      joinrecoveredValue29: {
if (arg2 != 2147483647) {
         recoveredValue34 = (int)(arg2);
         break joinrecoveredValue29;
      } else {
         int recoveredValue31 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).size();
         int recoveredValue32 = recoveredValue31;
         recoveredValue34 = (int)(recoveredValue32);
         break joinrecoveredValue29;
      }
      }
      int recoveredValue39;
      joinrecoveredValue35: {
if (arg4 != 0) {
         recoveredValue39 = (int)(arg4);
         break joinrecoveredValue35;
      } else {
         int recoveredValue37 = 1;
         recoveredValue39 = (int)(recoveredValue37);
         break joinrecoveredValue35;
      }
      }
      com.spire.presentation.packages.sprojr recoveredValue40 = com.spire.presentation.packages.sprojr.spr_u2022_;
      if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue40))) {
         int recoveredValue46;
         joinrecoveredValue41: {
   if (recoveredValue39 >= 0) {
            recoveredValue46 = (int)(recoveredValue39);
            break joinrecoveredValue41;
         } else {
            int recoveredValue43 = -(recoveredValue39);
            int recoveredValue44 = recoveredValue43;
            recoveredValue46 = (int)(recoveredValue44);
            break joinrecoveredValue41;
         }
         }
         int recoveredValue52;
         joinrecoveredValue47: {
   if (arg3 >= 0) {
            recoveredValue52 = (int)(arg3);
            break joinrecoveredValue47;
         } else {
            int recoveredValue49 = -(arg3);
            int recoveredValue50 = recoveredValue49;
            recoveredValue52 = (int)(recoveredValue50);
            break joinrecoveredValue47;
         }
         }
         int recoveredValue53 = 0;
         int recoveredValue54 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).size();
         int recoveredValue55 = (recoveredValue54 - 1);
         int recoveredValue56 = (recoveredValue52 - 1);
         int recoveredValue57 = (recoveredValue55 - recoveredValue56);
         int recoveredValue58 = recoveredValue57;
         int recoveredValue60 = (int)(recoveredValue53);
         int recoveredValue61 = (int)(recoveredValue58);
         int recoveredValue62 = (int)(recoveredValue57);
         int recoveredValue79;
         loopExitrecoveredValue59: {
   looprecoveredValue63: while (true) {
            if (recoveredValue62 < 0) {
               recoveredValue79 = (int)(recoveredValue60);
               break loopExitrecoveredValue59;
            } else {
               if (recoveredValue60 >= recoveredValue34) {
                  recoveredValue79 = (int)(recoveredValue60);
                  break loopExitrecoveredValue59;
               } else {
                  int recoveredValue66 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).size();
                  int recoveredValue73;
                  joinrecoveredValue67: {
            if (recoveredValue61 >= recoveredValue66) {
                     recoveredValue73 = (int)(recoveredValue60);
                     break joinrecoveredValue67;
                  } else {
                     int recoveredValue69 = recoveredValue60 + (1);
                     java.lang.Object recoveredValue70 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).get((int)(recoveredValue61));
                     boolean recoveredValue71 = ((com.spire.presentation.packages.sproor)(recoveredValue28)).add((java.lang.Object)(recoveredValue70));
                     recoveredValue73 = (int)(recoveredValue69);
                     break joinrecoveredValue67;
                  }
                  }
                  int recoveredValue74 = (recoveredValue61 - recoveredValue46);
                  int recoveredValue75 = recoveredValue74;
                  int recoveredValue76 = (int)(recoveredValue73);
                  int recoveredValue77 = (int)(recoveredValue75);
                  int recoveredValue78 = (int)(recoveredValue74);
                  recoveredValue60 = recoveredValue76;
                  recoveredValue61 = recoveredValue77;
                  recoveredValue62 = recoveredValue78;
                  continue looprecoveredValue63;
               }
            }
         }
         }
         return (com.spire.presentation.packages.sproor)(recoveredValue28);
      } else {
         com.spire.presentation.packages.sprojr recoveredValue80 = com.spire.presentation.packages.sprojr.spr_u00A9_;
         if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue80))) {
            int recoveredValue86;
            joinrecoveredValue81: {
      if (recoveredValue39 >= 0) {
               recoveredValue86 = (int)(recoveredValue39);
               break joinrecoveredValue81;
            } else {
               int recoveredValue83 = -(recoveredValue39);
               int recoveredValue84 = recoveredValue83;
               recoveredValue86 = (int)(recoveredValue84);
               break joinrecoveredValue81;
            }
            }
            int recoveredValue92;
            joinrecoveredValue87: {
      if (arg3 >= 0) {
               recoveredValue92 = (int)(arg3);
               break joinrecoveredValue87;
            } else {
               int recoveredValue89 = -(arg3);
               int recoveredValue90 = recoveredValue89;
               recoveredValue92 = (int)(recoveredValue90);
               break joinrecoveredValue87;
            }
            }
            int recoveredValue93 = 0;
            int recoveredValue94 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).size();
            int recoveredValue95 = (recoveredValue94 - 1);
            int recoveredValue96 = (recoveredValue92 - 1);
            int recoveredValue97 = (recoveredValue95 - recoveredValue96);
            int recoveredValue98 = recoveredValue97;
            int recoveredValue100 = (int)(recoveredValue93);
            int recoveredValue101 = (int)(recoveredValue98);
            int recoveredValue102 = (int)(recoveredValue97);
            int recoveredValue119;
            loopExitrecoveredValue99: {
      looprecoveredValue103: while (true) {
               if (recoveredValue102 < 0) {
                  recoveredValue119 = (int)(recoveredValue100);
                  break loopExitrecoveredValue99;
               } else {
                  if (recoveredValue100 >= recoveredValue34) {
                     recoveredValue119 = (int)(recoveredValue100);
                     break loopExitrecoveredValue99;
                  } else {
                     int recoveredValue106 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).size();
                     int recoveredValue113;
                     joinrecoveredValue107: {
               if (recoveredValue101 >= recoveredValue106) {
                        recoveredValue113 = (int)(recoveredValue100);
                        break joinrecoveredValue107;
                     } else {
                        int recoveredValue109 = recoveredValue100 + (1);
                        java.lang.Object recoveredValue110 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).get((int)(recoveredValue101));
                        boolean recoveredValue111 = ((com.spire.presentation.packages.sproor)(recoveredValue28)).add((java.lang.Object)(recoveredValue110));
                        recoveredValue113 = (int)(recoveredValue109);
                        break joinrecoveredValue107;
                     }
                     }
                     int recoveredValue114 = (recoveredValue101 - recoveredValue86);
                     int recoveredValue115 = recoveredValue114;
                     int recoveredValue116 = (int)(recoveredValue113);
                     int recoveredValue117 = (int)(recoveredValue115);
                     int recoveredValue118 = (int)(recoveredValue114);
                     recoveredValue100 = recoveredValue116;
                     recoveredValue101 = recoveredValue117;
                     recoveredValue102 = recoveredValue118;
                     continue looprecoveredValue103;
                  }
               }
            }
            }
            return (com.spire.presentation.packages.sproor)(recoveredValue28);
         } else {
            if (recoveredValue39 < 0) {
               int recoveredValue125;
               joinrecoveredValue120: {
         if (recoveredValue39 >= 0) {
                  recoveredValue125 = (int)(recoveredValue39);
                  break joinrecoveredValue120;
               } else {
                  int recoveredValue122 = -(recoveredValue39);
                  int recoveredValue123 = recoveredValue122;
                  recoveredValue125 = (int)(recoveredValue123);
                  break joinrecoveredValue120;
               }
               }
               int recoveredValue131;
               joinrecoveredValue126: {
         if (arg3 >= 0) {
                  recoveredValue131 = (int)(arg3);
                  break joinrecoveredValue126;
               } else {
                  int recoveredValue128 = -(arg3);
                  int recoveredValue129 = recoveredValue128;
                  recoveredValue131 = (int)(recoveredValue129);
                  break joinrecoveredValue126;
               }
               }
               int recoveredValue132 = 0;
               int recoveredValue133 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).size();
               int recoveredValue134 = (recoveredValue133 - 1);
               int recoveredValue135 = (recoveredValue131 - 1);
               int recoveredValue136 = (recoveredValue134 - recoveredValue135);
               int recoveredValue137 = recoveredValue136;
               int recoveredValue139 = (int)(recoveredValue132);
               int recoveredValue140 = (int)(recoveredValue137);
               int recoveredValue141 = (int)(recoveredValue136);
               int recoveredValue158;
               loopExitrecoveredValue138: {
         looprecoveredValue142: while (true) {
                  if (recoveredValue141 < 0) {
                     recoveredValue158 = (int)(recoveredValue139);
                     break loopExitrecoveredValue138;
                  } else {
                     if (recoveredValue139 >= recoveredValue34) {
                        recoveredValue158 = (int)(recoveredValue139);
                        break loopExitrecoveredValue138;
                     } else {
                        int recoveredValue145 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).size();
                        int recoveredValue152;
                        joinrecoveredValue146: {
                  if (recoveredValue140 >= recoveredValue145) {
                           recoveredValue152 = (int)(recoveredValue139);
                           break joinrecoveredValue146;
                        } else {
                           int recoveredValue148 = recoveredValue139 + (1);
                           java.lang.Object recoveredValue149 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).get((int)(recoveredValue140));
                           boolean recoveredValue150 = ((com.spire.presentation.packages.sproor)(recoveredValue28)).add((java.lang.Object)(recoveredValue149));
                           recoveredValue152 = (int)(recoveredValue148);
                           break joinrecoveredValue146;
                        }
                        }
                        int recoveredValue153 = (recoveredValue140 - recoveredValue125);
                        int recoveredValue154 = recoveredValue153;
                        int recoveredValue155 = (int)(recoveredValue152);
                        int recoveredValue156 = (int)(recoveredValue154);
                        int recoveredValue157 = (int)(recoveredValue153);
                        recoveredValue139 = recoveredValue155;
                        recoveredValue140 = recoveredValue156;
                        recoveredValue141 = recoveredValue157;
                        continue looprecoveredValue142;
                     }
                  }
               }
               }
               return (com.spire.presentation.packages.sproor)(recoveredValue28);
            } else {
               if (arg3 >= 0) {
                  int recoveredValue163;
                  joinrecoveredValue159: {
            if (recoveredValue39 > 0) {
                     recoveredValue163 = (int)(recoveredValue39);
                     break joinrecoveredValue159;
                  } else {
                     int recoveredValue161 = 1;
                     recoveredValue163 = (int)(recoveredValue161);
                     break joinrecoveredValue159;
                  }
                  }
                  int recoveredValue168;
                  joinrecoveredValue164: {
            if (arg3 > 0) {
                     recoveredValue168 = (int)(arg3);
                     break joinrecoveredValue164;
                  } else {
                     int recoveredValue166 = 1;
                     recoveredValue168 = (int)(recoveredValue166);
                     break joinrecoveredValue164;
                  }
                  }
                  int recoveredValue169 = (recoveredValue168 - 1);
                  int recoveredValue170 = (recoveredValue34 + recoveredValue169);
                  int recoveredValue171 = recoveredValue170;
                  int recoveredValue172 = (recoveredValue168 - 1);
                  int recoveredValue173 = recoveredValue172;
                  int recoveredValue174 = (int)(recoveredValue173);
                  int recoveredValue175 = (int)(recoveredValue172);
                  looprecoveredValue176: while (true) {
                     int recoveredValue177 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).size();
                     if (recoveredValue175 >= recoveredValue177) {
                        return (com.spire.presentation.packages.sproor)(recoveredValue28);
                     } else {
                        if (recoveredValue174 >= recoveredValue171) {
                           return (com.spire.presentation.packages.sproor)(recoveredValue28);
                        } else {
                           int recoveredValue178 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).size();
                           joinrecoveredValue179: {
                     if (recoveredValue174 >= recoveredValue178) {
                              
                              break joinrecoveredValue179;
                           } else {
                              java.lang.Object recoveredValue181 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).get((int)(recoveredValue174));
                              boolean recoveredValue182 = ((com.spire.presentation.packages.sproor)(recoveredValue28)).add((java.lang.Object)(recoveredValue181));
                              
                              break joinrecoveredValue179;
                           }
                           }
                           int recoveredValue184 = (recoveredValue174 + recoveredValue163);
                           int recoveredValue185 = recoveredValue184;
                           int recoveredValue186 = (int)(recoveredValue185);
                           int recoveredValue187 = (int)(recoveredValue184);
                           recoveredValue174 = recoveredValue186;
                           recoveredValue175 = recoveredValue187;
                           continue looprecoveredValue176;
                        }
                     }
                  }
               } else {
                  int recoveredValue193;
                  joinrecoveredValue188: {
            if (recoveredValue39 >= 0) {
                     recoveredValue193 = (int)(recoveredValue39);
                     break joinrecoveredValue188;
                  } else {
                     int recoveredValue190 = -(recoveredValue39);
                     int recoveredValue191 = recoveredValue190;
                     recoveredValue193 = (int)(recoveredValue191);
                     break joinrecoveredValue188;
                  }
                  }
                  int recoveredValue199;
                  joinrecoveredValue194: {
            if (arg3 >= 0) {
                     recoveredValue199 = (int)(arg3);
                     break joinrecoveredValue194;
                  } else {
                     int recoveredValue196 = -(arg3);
                     int recoveredValue197 = recoveredValue196;
                     recoveredValue199 = (int)(recoveredValue197);
                     break joinrecoveredValue194;
                  }
                  }
                  int recoveredValue200 = 0;
                  int recoveredValue201 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).size();
                  int recoveredValue202 = (recoveredValue201 - 1);
                  int recoveredValue203 = (recoveredValue199 - 1);
                  int recoveredValue204 = (recoveredValue202 - recoveredValue203);
                  int recoveredValue205 = recoveredValue204;
                  int recoveredValue207 = (int)(recoveredValue200);
                  int recoveredValue208 = (int)(recoveredValue205);
                  int recoveredValue209 = (int)(recoveredValue204);
                  int recoveredValue226;
                  loopExitrecoveredValue206: {
            looprecoveredValue210: while (true) {
                     if (recoveredValue209 < 0) {
                        recoveredValue226 = (int)(recoveredValue207);
                        break loopExitrecoveredValue206;
                     } else {
                        if (recoveredValue207 >= recoveredValue34) {
                           recoveredValue226 = (int)(recoveredValue207);
                           break loopExitrecoveredValue206;
                        } else {
                           int recoveredValue213 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).size();
                           int recoveredValue220;
                           joinrecoveredValue214: {
                     if (recoveredValue208 >= recoveredValue213) {
                              recoveredValue220 = (int)(recoveredValue207);
                              break joinrecoveredValue214;
                           } else {
                              int recoveredValue216 = recoveredValue207 + (1);
                              java.lang.Object recoveredValue217 = ((com.spire.presentation.packages.sproor)(recoveredValue2)).get((int)(recoveredValue208));
                              boolean recoveredValue218 = ((com.spire.presentation.packages.sproor)(recoveredValue28)).add((java.lang.Object)(recoveredValue217));
                              recoveredValue220 = (int)(recoveredValue216);
                              break joinrecoveredValue214;
                           }
                           }
                           int recoveredValue221 = (recoveredValue208 - recoveredValue193);
                           int recoveredValue222 = recoveredValue221;
                           int recoveredValue223 = (int)(recoveredValue220);
                           int recoveredValue224 = (int)(recoveredValue222);
                           int recoveredValue225 = (int)(recoveredValue221);
                           recoveredValue207 = recoveredValue223;
                           recoveredValue208 = recoveredValue224;
                           recoveredValue209 = recoveredValue225;
                           continue looprecoveredValue210;
                        }
                     }
                  }
                  }
                  return (com.spire.presentation.packages.sproor)(recoveredValue28);
               }
            }
         }
      }
   }

   private void spr_u2518__u253E_(com.spire.presentation.packages.sproor arg0, com.spire.presentation.packages.sprjkr arg1, boolean arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         com.spire.presentation.packages.sproor recoveredValue4 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u21C7__u2018_();
         int recoveredValue5 = ((com.spire.presentation.packages.sproor)(recoveredValue4)).size();
         if (recoveredValue2 >= recoveredValue5) {
            return;
         } else {
            com.spire.presentation.packages.sproor recoveredValue6 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u21C7__u2018_();
            java.lang.Object recoveredValue7 = ((com.spire.presentation.packages.sproor)(recoveredValue6)).get((int)(recoveredValue1));
            com.spire.presentation.packages.sprmpr recoveredValue8 = (com.spire.presentation.packages.sprmpr)((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.sprmpr recoveredValue9 = recoveredValue8;
            com.spire.presentation.packages.sproor recoveredValue10 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u21C7__u2018_();
            int recoveredValue11 = ((com.spire.presentation.packages.sproor)(recoveredValue10)).size();
            boolean recoveredValue12 = this.spr_u2122__u253D_((com.spire.presentation.packages.sprmpr)(recoveredValue9), (com.spire.presentation.packages.sprjkr)(arg1), (int)(recoveredValue1), (int)(recoveredValue11), (boolean)(arg2));
            joinrecoveredValue13: {
      if ((recoveredValue12 ? 1 : 0) == 0) {
               
               break joinrecoveredValue13;
            } else {
               boolean recoveredValue15 = ((com.spire.presentation.packages.sproor)(arg0)).add((java.lang.Object)(recoveredValue9));
               
               break joinrecoveredValue13;
            }
            }
            int recoveredValue17 = recoveredValue1 + (1);
            recoveredValue9.spr_u2518__u253E_((com.spire.presentation.packages.sproor)(arg0), (com.spire.presentation.packages.sprjkr)(arg1), (boolean)(arg2));
            int recoveredValue18 = (int)(recoveredValue17);
            int recoveredValue19 = (int)(recoveredValue17);
            recoveredValue1 = recoveredValue18;
            recoveredValue2 = recoveredValue19;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u2591__u253D_(com.spire.presentation.packages.sproor arg0, com.spire.presentation.packages.sprjkr arg1, boolean arg2) {
      com.spire.presentation.packages.sprmpr recoveredValue0 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
      if (recoveredValue0 == null) {
         return;
      } else {
         int recoveredValue1 = 0;
         int recoveredValue2 = 0;
         int recoveredValue3 = (int)(recoveredValue1);
         int recoveredValue4 = (int)(recoveredValue2);
         int recoveredValue5 = (int)(0);
         looprecoveredValue6: while (true) {
            com.spire.presentation.packages.sprmpr recoveredValue7 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
            com.spire.presentation.packages.sproor recoveredValue8 = ((com.spire.presentation.packages.sprmpr)(recoveredValue7)).spr_u21C7__u2018_();
            int recoveredValue9 = ((com.spire.presentation.packages.sproor)(recoveredValue8)).size();
            if (recoveredValue5 >= recoveredValue9) {
               return;
            } else {
               com.spire.presentation.packages.sprmpr recoveredValue10 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
               com.spire.presentation.packages.sproor recoveredValue11 = ((com.spire.presentation.packages.sprmpr)(recoveredValue10)).spr_u21C7__u2018_();
               java.lang.Object recoveredValue12 = ((com.spire.presentation.packages.sproor)(recoveredValue11)).get((int)(recoveredValue4));
               com.spire.presentation.packages.sprmpr recoveredValue13 = (com.spire.presentation.packages.sprmpr)((java.lang.Object)(recoveredValue12));
               com.spire.presentation.packages.sprmpr recoveredValue14 = recoveredValue13;
               int recoveredValue26;
               joinrecoveredValue15: {
         if (recoveredValue3 == 0) {
                  if (((java.lang.Object)(recoveredValue14)) != ((java.lang.Object)(this))) {
                     recoveredValue26 = (int)(recoveredValue3);
                     break joinrecoveredValue15;
                  } else {
                     int recoveredValue17 = 1;
                     recoveredValue26 = (int)(recoveredValue17);
                     break joinrecoveredValue15;
                  }
               } else {
                  com.spire.presentation.packages.sprmpr recoveredValue19 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
                  com.spire.presentation.packages.sproor recoveredValue20 = ((com.spire.presentation.packages.sprmpr)(recoveredValue19)).spr_u21C7__u2018_();
                  int recoveredValue21 = ((com.spire.presentation.packages.sproor)(recoveredValue20)).size();
                  boolean recoveredValue22 = this.spr_u2122__u253D_((com.spire.presentation.packages.sprmpr)(recoveredValue14), (com.spire.presentation.packages.sprjkr)(arg1), (int)(recoveredValue4), (int)(recoveredValue21), (boolean)(arg2));
                  if ((recoveredValue22 ? 1 : 0) == 0) {
                     recoveredValue26 = (int)(recoveredValue3);
                     break joinrecoveredValue15;
                  } else {
                     boolean recoveredValue24 = ((com.spire.presentation.packages.sproor)(arg0)).add((java.lang.Object)(recoveredValue14));
                     recoveredValue26 = (int)(recoveredValue3);
                     break joinrecoveredValue15;
                  }
               }
               }
               int recoveredValue27 = recoveredValue4 + (1);
               int recoveredValue28 = (int)(recoveredValue26);
               int recoveredValue29 = (int)(recoveredValue27);
               int recoveredValue30 = (int)(recoveredValue27);
               recoveredValue3 = recoveredValue28;
               recoveredValue4 = recoveredValue29;
               recoveredValue5 = recoveredValue30;
               continue looprecoveredValue6;
            }
         }
      }
   }

   private void spr_u2588__u253D_(com.spire.presentation.packages.sproor arg0, com.spire.presentation.packages.sprjkr arg1) {
      com.spire.presentation.packages.sprmpr recoveredValue0 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprmpr recoveredValue1 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
         com.spire.presentation.packages.sproor recoveredValue2 = ((com.spire.presentation.packages.sprmpr)(recoveredValue1)).spr_u21C7__u2018_();
         java.util.Iterator recoveredValue3 = ((java.lang.Iterable)(recoveredValue2)).iterator();
         java.util.Iterator recoveredValue4 = recoveredValue3;
         looprecoveredValue5: while (true) {
            boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
            if ((recoveredValue6 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue4)).next();
               com.spire.presentation.packages.sprmpr recoveredValue8 = (com.spire.presentation.packages.sprmpr)((java.lang.Object)(recoveredValue7));
               com.spire.presentation.packages.sprmpr recoveredValue9 = recoveredValue8;
               if (!(((java.lang.Object)(recoveredValue8)) != ((java.lang.Object)(this)))) {
                  return;
               }
               com.spire.presentation.packages.sprclr recoveredValue10 = ((com.spire.presentation.packages.sprmpr)(recoveredValue9)).spr_u2583_();
               boolean recoveredValue11 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u250E__u253E_((com.spire.presentation.packages.sprclr)(recoveredValue10), (com.spire.presentation.packages.sprjkr)(arg1));
               if ((recoveredValue11 ? 1 : 0) == 0) {
                  continue looprecoveredValue5;
               } else {
                  boolean recoveredValue12 = ((com.spire.presentation.packages.sproor)(arg0)).add((java.lang.Object)(recoveredValue9));
                  continue looprecoveredValue5;
               }
            }
         }
      }
   }

   private void spr_u3181__u253D_(com.spire.presentation.packages.sproor arg0, com.spire.presentation.packages.sprjkr arg1, boolean arg2) {
      com.spire.presentation.packages.sprmpr recoveredValue0 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprmpr recoveredValue1 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u2020_;
         com.spire.presentation.packages.sproor recoveredValue2 = ((com.spire.presentation.packages.sprmpr)(recoveredValue1)).spr_u21C7__u2018_();
         java.util.Iterator recoveredValue3 = ((java.lang.Iterable)(recoveredValue2)).iterator();
         java.util.Iterator recoveredValue4 = recoveredValue3;
         java.util.Iterator recoveredValue5 = (java.util.Iterator)(recoveredValue3);
         looprecoveredValue6: while (true) {
            boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
            if ((recoveredValue7 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue8 = ((java.util.Iterator)(recoveredValue4)).next();
               com.spire.presentation.packages.sprmpr recoveredValue9 = (com.spire.presentation.packages.sprmpr)((java.lang.Object)(recoveredValue8));
               com.spire.presentation.packages.sprmpr recoveredValue10 = recoveredValue9;
               if (!(((java.lang.Object)(recoveredValue9)) != ((java.lang.Object)(this)))) {
                  return;
               }
               recoveredValue10.spr_u2579__u253D_((com.spire.presentation.packages.sproor)(arg0), (com.spire.presentation.packages.sprjkr)(arg1), (boolean)(arg2));
               java.util.Iterator recoveredValue11 = (java.util.Iterator)(recoveredValue4);
               recoveredValue5 = recoveredValue11;
               continue looprecoveredValue6;
            }
         }
      }
   }

   private void spr_u250D__u253E_(com.spire.presentation.packages.sproor arg0, com.spire.presentation.packages.sprjkr arg1) {
      com.spire.presentation.packages.sprmpr recoveredValue0 = (com.spire.presentation.packages.sprmpr)(this);
      com.spire.presentation.packages.sprmpr recoveredValue1 = (com.spire.presentation.packages.sprmpr)(this);
      looprecoveredValue2: while (true) {
         com.spire.presentation.packages.sprmpr recoveredValue3 = ((com.spire.presentation.packages.sprmpr)(recoveredValue1)).spr_u2020_;
         if (recoveredValue3 == null) {
            com.spire.presentation.packages.sprclr recoveredValue4 = ((com.spire.presentation.packages.sprmpr)(recoveredValue0)).spr_u2583_();
            boolean recoveredValue5 = ((com.spire.presentation.packages.sprmpr)(this)).spr_u250E__u253E_((com.spire.presentation.packages.sprclr)(recoveredValue4), (com.spire.presentation.packages.sprjkr)(arg1));
            joinrecoveredValue6: {
      if ((recoveredValue5 ? 1 : 0) == 0) {
               
               break joinrecoveredValue6;
            } else {
               boolean recoveredValue8 = ((com.spire.presentation.packages.sproor)(arg0)).add((java.lang.Object)(recoveredValue0));
               
               break joinrecoveredValue6;
            }
            }
            return;
         } else {
            com.spire.presentation.packages.sprmpr recoveredValue10 = ((com.spire.presentation.packages.sprmpr)(recoveredValue0)).spr_u2020_;
            com.spire.presentation.packages.sprmpr recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.sprmpr recoveredValue12 = (com.spire.presentation.packages.sprmpr)(recoveredValue11);
            com.spire.presentation.packages.sprmpr recoveredValue13 = (com.spire.presentation.packages.sprmpr)(recoveredValue10);
            recoveredValue0 = recoveredValue12;
            recoveredValue1 = recoveredValue13;
            continue looprecoveredValue2;
         }
      }
   }
}
