package com.spire.presentation.packages;

public class sprmuaa {
   public sprwpaa spr_u2026_;
   public sprkyaa spr_u203C_;
   public long spr_u201D_ = 1L;
   public short spr_u2031_;

   public boolean spr_u00A7__u25A2_/* $VF was: spr§▢ */() {
      if (this.spr_u2026_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() <= 0 && this.spr_u2031_ == -1) {
         int a;
         for (int j = a = 0; j < 5; j = ++a) {
            if (this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(a).spr_u2031_ > 0 || this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(a).spr_u203C_ > 0) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public void spr_u2020__u25A2_/* $VF was: spr†▢ */(sprfqy sprfqy) {
      int j = 0;
      sprfqy.spr_u2511__u2590_/* $VF was: spr┑▐ */(this.spr_u2026_);
      sprfqy.spr_u253F__u258F_/* $VF was: spr┿▏ */(this.spr_u2031_);

      for (int a = 0; j < 5; j = a) {
         sprfqy.spr_u2511__u258F_/* $VF was: spr┑▏ */()[a] = this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(a).spr_u2511__u258F_/* $VF was: spr┑▏ */();
         short[] ashort = sprfqy.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */();
         int k = a;
         short short1 = this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(a).spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */();
         a++;
         ashort[k] = short1;
      }
   }

   public short spr_u3180__u25A2_/* $VF was: sprㆀ▢ */() {
      return this.spr_u2031_;
   }

   public void spr_u251E__u25A2_/* $VF was: spr┞▢ */(sprdga sprdga) {
      if (sprdga == null) {
         sprvvaa[] a = this.spr_u203C_.spr_u2031_;
         int i = this.spr_u203C_.spr_u2031_.length;

         int ax;
         for (int k = ax = 0; k < i; k = ++ax) {
            sprvvaa axx;
            if ((axx = a[ax]).spr_u2031_ < 0) {
               axx.spr_u2031_ = 0;
            }

            if (axx.spr_u203C_ < 0) {
               axx.spr_u203C_ = 0;
            }
         }
      } else {
         short short1;
         short short2 = short1 = 0;

         while (short2 < this.spr_u203C_.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
            sprvvaa sprvvaax;
            if ((sprvvaax = this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(short1)).spr_u2031_ >= 0 && sprvvaax.spr_u203C_ >= 0) {
               short2 = short1;
            } else {
               sprvvaa sprvvaa = sprvvaax;
               sprtiy sprtiy = null;

               label46: {
                  try {
                     sprtiy = sprdga.spr_u203B__u00A7_/* $VF was: spr※§ */(short1).spr_u201D_;
                  } catch (Exception exception) {
                     sprvvaa = sprvvaax;
                     exception.printStackTrace();
                     break label46;
                  }

                  sprvvaa = sprvvaax;
               }

               if (sprvvaa.spr_u2031_ < 0) {
                  sprvvaax.spr_u2031_ = sprtiy.spr_u2023_;
               }

               if (sprvvaax.spr_u203C_ < 0) {
                  sprvvaax.spr_u203C_ = sprtiy.spr_u2020_;
               }

               short2 = short1;
            }

            short2 = short1 = (short)(short2 + 1);
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int k1 = (2 ^ 5) << 4 ^ 4 << 1;
      int l1 = (2 ^ 5) << 3 ^ 3 ^ 5;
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

   public sprkyaa spr_u2153__u2013_/* $VF was: spr⅓– */() {
      return this.spr_u203C_;
   }

   public long spr_u201D_/* $VF was: spr” */() {
      return (this.spr_u201D_ & 4294967295L) + (this.spr_u2026_.spr_u2031_ & 4294967295L);
   }

   public sprmuaa() {
      this.spr_u2026_ = null;
      this.spr_u2031_ = -1;
      sprvvaa[] asprvvaa = new sprvvaa[5];
      boolean flag = true;
      asprvvaa[0] = new sprvvaa(this, (short)-1, (short)-1);
      asprvvaa[1] = new sprvvaa(this, (short)-1, (short)-1);
      asprvvaa[2] = new sprvvaa(this, (short)-1, (short)-1);
      asprvvaa[3] = new sprvvaa(this, (short)-1, (short)-1);
      asprvvaa[4] = new sprvvaa(this, (short)-1, (short)-1);
      this.spr_u203C_ = new sprkyaa(asprvvaa);
      this.spr_u2026_ = new sprwpaa();
   }

   public sprwpaa spr_u2519__u258F_/* $VF was: spr┙▏ */() {
      return this.spr_u2026_;
   }

   public sprmuaa(sprfqy sprfqy) {
      this.spr_u2026_ = null;
      this.spr_u2031_ = -1;
      if (sprfqy != null) {
         sprvvaa[] asprvvaa = new sprvvaa[5];
         boolean flag = true;
         asprvvaa[0] = new sprvvaa(this, sprfqy.spr_u2511__u258F_/* $VF was: spr┑▏ */()[0], sprfqy.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */()[0]);
         asprvvaa[1] = new sprvvaa(this, sprfqy.spr_u2511__u258F_/* $VF was: spr┑▏ */()[1], sprfqy.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */()[1]);
         asprvvaa[2] = new sprvvaa(this, sprfqy.spr_u2511__u258F_/* $VF was: spr┑▏ */()[2], sprfqy.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */()[2]);
         asprvvaa[3] = new sprvvaa(this, sprfqy.spr_u2511__u258F_/* $VF was: spr┑▏ */()[3], sprfqy.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */()[3]);
         asprvvaa[4] = new sprvvaa(this, sprfqy.spr_u2511__u258F_/* $VF was: spr┑▏ */()[4], sprfqy.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */()[4]);
         this.spr_u203C_ = new sprkyaa(asprvvaa);
         this.spr_u2026_ = sprfqy.spr_u2519__u258F_/* $VF was: spr┙▏ */();
         this.spr_u2031_ = sprfqy.spr_u2031__u2590_/* $VF was: spr‱▐ */();
      } else {
         sprvvaa[] asprvvaa1 = new sprvvaa[5];
         boolean flag1 = true;
         asprvvaa1[0] = new sprvvaa(this, (short)-1, (short)-1);
         asprvvaa1[1] = new sprvvaa(this, (short)-1, (short)-1);
         asprvvaa1[2] = new sprvvaa(this, (short)-1, (short)-1);
         asprvvaa1[3] = new sprvvaa(this, (short)-1, (short)-1);
         asprvvaa1[4] = new sprvvaa(this, (short)-1, (short)-1);
         this.spr_u203C_ = new sprkyaa(asprvvaa1);
         this.spr_u2026_ = new sprwpaa();
      }
   }

   public void spr_u201C__u25A2_/* $VF was: spr“▢ */(short i) {
      if (i < -1) {
         i = -1;
      }

      if (i != this.spr_u2031_) {
         this.spr_u2031_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

      private void spr_u2546__u253F_() {
      long recoveredValue0 = ((com.spire.presentation.packages.sprmuaa)(this)).spr_u201D_;
      long recoveredValue1 = (recoveredValue0 + 1L);
      ((com.spire.presentation.packages.sprmuaa)(this)).spr_u201D_ = recoveredValue1;
      return;
   }


   public static void spr_u215D__u25A4_(com.spire.presentation.packages.sprmuaa arg0) {
      arg0.spr_u2546__u253F_();
      return;
   }
}
