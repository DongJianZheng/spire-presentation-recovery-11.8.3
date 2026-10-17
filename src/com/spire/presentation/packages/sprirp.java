package com.spire.presentation.packages;


import com.spire.presentation.packages.spreoq;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkpp;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvrb;
@sprtea
public class sprirp implements Cloneable {
   private int spr_u2020_;
   private short[] spr_u2026_;
   private Object[] spr_u203C_;
   private static final int spr_u201D_ = 16;
   private int[] spr_u2031_;

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      if (this.spr_u2031_ != null) {
         this.spr_u3027__u2529_/* $VF was: spr〧┩ */(i);
      } else {
         this.spr_u2531__u2529_/* $VF was: spr┱┩ */(i);
      }
   }

   public boolean spr_u252B__u2529_/* $VF was: spr┫┩ */(int i) {
      return this.spr_u203C_ == null ? false : this.spr_u3181__u2522_/* $VF was: sprㆁ┢ */(i) >= 0;
   }

   public int spr_u3020__u2526_/* $VF was: spr〠┦ */(Object object) {
      return this.spr_u203C_ == null ? -1 : sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u203C_, object, 0, this.spr_u2020_);
   }

   public int spr_u2153__u2326_/* $VF was: spr⅓⌦ */(int i) {
      if (this.spr_u203C_ == null || i < 0 || i >= this.spr_u2020_) {
         throw new IllegalArgumentException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Obmbrfkfm#qbrf%#vm{fg"));
      } else {
         return this.spr_u2031_ != null ? this.spr_u2031_[i] : this.spr_u2026_[i];
      }
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public void spr_u2557__u251F_/* $VF was: spr╗┟ */(int i, Object object) {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      if (i >= 0 && i < this.spr_u2020_) {
         this.spr_u203C_[i] = object;
      } else {
         throw new IllegalArgumentException(spreoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Kpipvtoti1upvt!1r\u007f\u007ftc"));
      }
   }

   public boolean spr_u2122__u2522_/* $VF was: spr™┢ */(int... aint) {
      if (this.spr_u203C_ == null) {
         return false;
      }

      int i;
      for (int j = i = 0; j < aint.length; j = ++i) {
         if (this.spr_u252B__u2529_/* $VF was: spr┫┩ */(aint[i])) {
            return true;
         }
      }

      return false;
   }

   public Object spr_u2534_/* $VF was: spr┴ */(int i) {
      if (this.spr_u203C_ == null) {
         return null;
      }

      int j;
      return (j = this.spr_u3181__u2522_/* $VF was: sprㆁ┢ */(i)) >= 0 ? this.spr_u203C_[j] : null;
   }

   public Object spr_u253C__u250D_/* $VF was: spr┼┍ */(int i) {
      if (this.spr_u203C_ != null && i >= 0 && i < this.spr_u2020_) {
         return this.spr_u203C_[i];
      } else {
         throw new IllegalArgumentException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Obmbrfkfm#qbrf%#vm{fg"));
      }
   }

   public void spr_u00A7__u250D_/* $VF was: spr§┍ */() {
      this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u2020_);
   }

   public boolean spr_u2543__u2525_/* $VF was: spr╃┥ */(Object object) {
      return this.spr_u203C_ == null ? false : this.spr_u3020__u2526_/* $VF was: spr〠┦ */(object) >= 0;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_ == null ? 0 : this.spr_u2020_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 1;
      int k1 = 4 << 4 ^ 2 << 2 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 5;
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

   public sprirp spr_u2590__u2529_/* $VF was: spr▐┩ */() {
      if (this.spr_u203C_ == null) {
         return (sprirp)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
      }

      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      sprirp sprirpx = (sprirp)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
      sprirpx.spr_u2020_ = 0;
      sprirp sprirpx__local136_14 = sprirpx;
      if (this.spr_u2031_ != null) {
         int[] aint = new int[this.spr_u2031_.length];
         boolean flag2 = true;
         sprirpx__local136_14.spr_u2031_ = aint;
      } else {
         short[] ashort = new short[this.spr_u2026_.length];
         boolean flag = true;
         sprirpx__local136_14.spr_u2026_ = ashort;
      }

      Object[] aobject = new Object[this.spr_u203C_.length];
      boolean flag1 = true;
      sprirpx__local136_14.spr_u203C_ = aobject;
      return sprirpx__local136_14;
   }

   public void spr_u222F__u2506_/* $VF was: spr∯┆ */(int i, Object object) {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      if (this.spr_u2031_ != null) {
         this.spr_u257F__u2529_/* $VF was: spr╿┩ */(i, object);
      } else if (i > 32767) {
         this.spr_u2587__u2522_/* $VF was: spr▇┢ */();
         this.spr_u257F__u2529_/* $VF was: spr╿┩ */(i, object);
      } else {
         this.spr_u2030__u2522_/* $VF was: spr‰┢ */((short)i, object);
      }
   }

   public sprirp(int i) {
      if (i < 0) {
         throw new IllegalArgumentException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Obmbrfkfm#qbrf%#vmvwvbs@~s~`vwf"));
      }

      short[] ashort = new short[i];
      boolean flag1 = true;
      this.spr_u2026_ = ashort;
      this.spr_u2031_ = null;
      Object[] aobject = new Object[i];
      boolean flag = true;
      this.spr_u203C_ = aobject;
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return this.spr_u2031_ != null ? this.spr_u2031_.length : this.spr_u2026_.length;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2020_ = 0;
      this.spr_u2031_ = null;
      this.spr_u2026_ = null;
      this.spr_u203C_ = null;
   }

   public void spr_u222B__u2514_/* $VF was: spr∫└ */(int i, Object object) {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      if (this.spr_u2031_ != null) {
         this.spr_u25A2__u2529_/* $VF was: spr▢┩ */(i, object);
      } else if (i > 32767) {
         this.spr_u2587__u2522_/* $VF was: spr▇┢ */();
         this.spr_u25A2__u2529_/* $VF was: spr▢┩ */(i, object);
      } else {
         this.spr_u2547__u2522_/* $VF was: spr╇┢ */((short)i, object);
      }
   }

   public boolean spr_u2534__u2522_/* $VF was: spr┴┢ */(int i) {
      return this.spr_u203C_ == null ? false : this.spr_u3181__u2522_/* $VF was: sprㆁ┢ */(i) >= 0;
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      if (this.spr_u203C_ != null && i >= 0 && i < this.spr_u2020_) {
         this.spr_u2020_--;
         if (i < this.spr_u2020_) {
            sprirp sprirp;
            if (this.spr_u2031_ != null) {
               int j = i + 1;
               sprirp = this;
               System.arraycopy(this.spr_u2031_, j, this.spr_u2031_, i, this.spr_u2020_ - i);
            } else {
               sprirp = this;
               System.arraycopy(this.spr_u2026_, i + 1, this.spr_u2026_, i, this.spr_u2020_ - i);
            }

            System.arraycopy(sprirp.spr_u203C_, i + 1, this.spr_u203C_, i, this.spr_u2020_ - i);
         }

         sprirp sprirpx;
         if (this.spr_u2031_ != null) {
            sprirpx = this;
            this.spr_u2031_[this.spr_u2020_] = 0;
         } else {
            sprirpx = this;
            this.spr_u2026_[this.spr_u2020_] = 0;
         }

         sprirpx.spr_u203C_[this.spr_u2020_] = null;
      } else {
         throw new IllegalArgumentException(spreoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Kpipvtoti1upvt!1r\u007f\u007ftc"));
      }
   }

   public sprirp() {
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
      this.spr_u203C_ = null;
   }

   public void spr_u258B__u2514_/* $VF was: spr▋└ */(int i) {
      int j;
      if ((j = this.spr_u3181__u2522_/* $VF was: sprㆁ┢ */(i)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(j);
      }
   }

   public int spr_u3181__u2522_/* $VF was: sprㆁ┢ */(int i) {
      if (this.spr_u203C_ == null) {
         return -1;
      }

      int j;
      int k;
      if (this.spr_u2031_ != null) {
         k = j = sprkpp.spr_u257A__u252B_/* $VF was: spr╺┫ */(this.spr_u2031_, 0, this.spr_u2020_, i);
      } else {
         j = i > 32767 ? -1 : sprkpp.spr_u257B__u2523_/* $VF was: spr╻┣ */(this.spr_u2026_, 0, this.spr_u2020_, (short)i);
         k = j;
      }

      return k >= 0 ? j : -1;
   }

   
       private /* synthetic */ void spr_u2523__u2013_() {
           if (this.spr_u203C_ != null) {
               return;
           }
           sprirp sprirp2 = this;
           sprirp2.spr_u2026_ = new short[16];
           sprirp2.spr_u2031_ = null;
           this.spr_u203C_ = new Object[16];
       }

   private /* synthetic */ void spr_u257F__u2529_(int arg0, Object arg1) {
        sprirp sprirp2 = this;
        sprirp2.spr_u2523__u2013_();
        int n = sprkpp.spr_u257A__u252B_((int[])sprirp2.spr_u2031_, (int)0, (int)this.spr_u2020_, (int)arg0);
        if (n >= 0) {
            this.spr_u203C_[n] = arg1;
            return;
        }
        this.spr_u25CF__u2529_(~n, arg0, arg1);
    }

   private /* synthetic */ void spr_u2587__u2522_() {
        int n;
        sprirp sprirp2 = this;
        sprirp2.spr_u2523__u2013_();
        sprirp2.spr_u2031_ = new int[sprirp2.spr_u2026_.length];
        int n2 = n = 0;
        while (n2 < this.spr_u2026_.length) {
            sprirp sprirp3 = this;
            int n3 = n++;
            sprirp3.spr_u2031_[n3] = sprirp3.spr_u2026_[n3];
            n2 = n;
        }
        this.spr_u2026_ = null;
    }

   private /* synthetic */ void spr_u25A2__u2529_(int arg0, Object arg1) {
        sprirp sprirp2 = this;
        sprirp2.spr_u2523__u2013_();
        int n = sprkpp.spr_u257A__u252B_((int[])sprirp2.spr_u2031_, (int)0, (int)this.spr_u2020_, (int)arg0);
        if (n >= 0) {
            throw new IllegalArgumentException(spreoq.spr_u2156__u201C_((String)"\u007fdk}rrze~"));
        }
        this.spr_u25CF__u2529_(~n, arg0, arg1);
    }

   private /* synthetic */ void spr_u25CF__u2529_(int arg0, int arg1, Object arg2) {
        sprirp sprirp2 = this;
        sprirp2.spr_u2523__u2013_();
        if (sprirp2.spr_u2020_ == this.spr_u2031_.length) {
            sprirp sprirp3 = this;
            sprirp3.spr_u201D__u2522_(sprirp3.spr_u2020_ + 1);
        }
        if (arg0 < this.spr_u2020_) {
            sprirp sprirp4 = this;
            System.arraycopy(this.spr_u2031_, arg0, sprirp4.spr_u2031_, arg0 + 1, this.spr_u2020_ - arg0);
            int n = arg0;
            System.arraycopy(sprirp4.spr_u203C_, n, this.spr_u203C_, n + 1, this.spr_u2020_ - arg0);
        }
        sprirp sprirp5 = this;
        sprirp5.spr_u2031_[arg0] = arg1;
        sprirp5.spr_u203C_[arg0] = arg2;
        ++sprirp5.spr_u2020_;
    }

   private void spr_u201D__u2522_(int arg0) {
      int[] recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = recoveredValue0.length;
      if (recoveredValue1 != 0) {
         int[] recoveredValue2 = this.spr_u2031_;
         int recoveredValue3 = recoveredValue2.length;
         int recoveredValue4 = (recoveredValue3 * 2);
         int recoveredValue5 = recoveredValue4;
         if (recoveredValue5 >= arg0) {
            this.spr_u3027__u2529_((int)(recoveredValue5));
            return;
         } else {
            int recoveredValue6 = arg0;
            this.spr_u3027__u2529_((int)(recoveredValue6));
            return;
         }
      } else {
         int recoveredValue7 = 16;
         if (recoveredValue7 >= arg0) {
            this.spr_u3027__u2529_((int)(recoveredValue7));
            return;
         } else {
            int recoveredValue8 = arg0;
            this.spr_u3027__u2529_((int)(recoveredValue8));
            return;
         }
      }
   }

   private void spr_u2030__u2522_(short arg0, java.lang.Object arg1) {
      this.spr_u2523__u2013_();
      short[] recoveredValue0 = this.spr_u2026_;
      int recoveredValue1 = this.spr_u2020_;
      int recoveredValue2 = com.spire.presentation.packages.sprkpp.spr_u257B__u2523_((short[])(recoveredValue0), (int)(0), (int)(recoveredValue1), (short)(arg0));
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue2 < 0) {
         int recoveredValue4 = (recoveredValue3 ^ -1);
         this.spr_u2555__u2522_((int)(recoveredValue4), (short)(arg0), (java.lang.Object)(arg1));
         return;
      } else {
         java.lang.Object[] recoveredValue5 = this.spr_u203C_;
         ((java.lang.Object[])(recoveredValue5))[recoveredValue3] = arg1;
         return;
      }
   }

   private void spr_u2555__u2522_(int arg0, short arg1, java.lang.Object arg2) {
      this.spr_u2523__u2013_();
      int recoveredValue0 = this.spr_u2020_;
      short[] recoveredValue1 = this.spr_u2026_;
      int recoveredValue2 = recoveredValue1.length;
      if (recoveredValue0 != recoveredValue2) {
         int recoveredValue3 = this.spr_u2020_;
         if (arg0 >= recoveredValue3) {
            short[] recoveredValue4 = this.spr_u2026_;
            recoveredValue4[arg0] = arg1;
            java.lang.Object[] recoveredValue5 = this.spr_u203C_;
            ((java.lang.Object[])(recoveredValue5))[arg0] = arg2;
            int recoveredValue6 = this.spr_u2020_;
            int recoveredValue7 = (recoveredValue6 + 1);
            this.spr_u2020_ = recoveredValue7;
            return;
         } else {
            short[] recoveredValue8 = this.spr_u2026_;
            short[] recoveredValue9 = this.spr_u2026_;
            int recoveredValue10 = (arg0 + 1);
            int recoveredValue11 = this.spr_u2020_;
            int recoveredValue12 = (recoveredValue11 - arg0);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue8), (int)(arg0), (java.lang.Object)(recoveredValue9), (int)(recoveredValue10), (int)(recoveredValue12));
            java.lang.Object[] recoveredValue13 = this.spr_u203C_;
            java.lang.Object[] recoveredValue14 = this.spr_u203C_;
            int recoveredValue15 = (arg0 + 1);
            int recoveredValue16 = this.spr_u2020_;
            int recoveredValue17 = (recoveredValue16 - arg0);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(arg0), (java.lang.Object)(recoveredValue14), (int)(recoveredValue15), (int)(recoveredValue17));
            short[] recoveredValue18 = this.spr_u2026_;
            recoveredValue18[arg0] = arg1;
            java.lang.Object[] recoveredValue19 = this.spr_u203C_;
            ((java.lang.Object[])(recoveredValue19))[arg0] = arg2;
            int recoveredValue20 = this.spr_u2020_;
            int recoveredValue21 = (recoveredValue20 + 1);
            this.spr_u2020_ = recoveredValue21;
            return;
         }
      } else {
         int recoveredValue22 = this.spr_u2020_;
         int recoveredValue23 = (recoveredValue22 + 1);
         this.spr_u2579__u2522_((int)(recoveredValue23));
         int recoveredValue24 = this.spr_u2020_;
         if (arg0 >= recoveredValue24) {
            short[] recoveredValue25 = this.spr_u2026_;
            recoveredValue25[arg0] = arg1;
            java.lang.Object[] recoveredValue26 = this.spr_u203C_;
            ((java.lang.Object[])(recoveredValue26))[arg0] = arg2;
            int recoveredValue27 = this.spr_u2020_;
            int recoveredValue28 = (recoveredValue27 + 1);
            this.spr_u2020_ = recoveredValue28;
            return;
         } else {
            short[] recoveredValue29 = this.spr_u2026_;
            short[] recoveredValue30 = this.spr_u2026_;
            int recoveredValue31 = (arg0 + 1);
            int recoveredValue32 = this.spr_u2020_;
            int recoveredValue33 = (recoveredValue32 - arg0);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue29), (int)(arg0), (java.lang.Object)(recoveredValue30), (int)(recoveredValue31), (int)(recoveredValue33));
            java.lang.Object[] recoveredValue34 = this.spr_u203C_;
            java.lang.Object[] recoveredValue35 = this.spr_u203C_;
            int recoveredValue36 = (arg0 + 1);
            int recoveredValue37 = this.spr_u2020_;
            int recoveredValue38 = (recoveredValue37 - arg0);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue34), (int)(arg0), (java.lang.Object)(recoveredValue35), (int)(recoveredValue36), (int)(recoveredValue38));
            short[] recoveredValue39 = this.spr_u2026_;
            recoveredValue39[arg0] = arg1;
            java.lang.Object[] recoveredValue40 = this.spr_u203C_;
            ((java.lang.Object[])(recoveredValue40))[arg0] = arg2;
            int recoveredValue41 = this.spr_u2020_;
            int recoveredValue42 = (recoveredValue41 + 1);
            this.spr_u2020_ = recoveredValue42;
            return;
         }
      }
   }

   private void spr_u2531__u2529_(int arg0) {
      short[] recoveredValue0 = ((com.spire.presentation.packages.sprirp)(this)).spr_u2026_;
      int recoveredValue1 = recoveredValue0.length;
      if (arg0 == recoveredValue1) {
         return;
      } else {
         int recoveredValue2 = ((com.spire.presentation.packages.sprirp)(this)).spr_u2020_;
         if (!(arg0 >= recoveredValue2)) {
            java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spreoq.spr_u2156__u201C_((java.lang.String)(("Kpipvtoti1upvt!1mpwd~"))))));
            throw recoveredValue6;
         }
         if (!(arg0 <= 0)) {
            short[] recoveredValue7 = new short[arg0];
            short[] recoveredValue8 = recoveredValue7;
            java.lang.Object[] recoveredValue9 = new java.lang.Object[arg0];
            java.lang.Object[] recoveredValue10 = recoveredValue9;
            int recoveredValue11 = ((com.spire.presentation.packages.sprirp)(this)).spr_u2020_;
            if (recoveredValue11 <= 0) {
               ((com.spire.presentation.packages.sprirp)(this)).spr_u2026_ = recoveredValue8;
               ((com.spire.presentation.packages.sprirp)(this)).spr_u203C_ = recoveredValue10;
               return;
            } else {
               short[] recoveredValue12 = ((com.spire.presentation.packages.sprirp)(this)).spr_u2026_;
               int recoveredValue13 = ((com.spire.presentation.packages.sprirp)(this)).spr_u2020_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue8), (int)(0), (int)(recoveredValue13));
               java.lang.Object[] recoveredValue14 = ((com.spire.presentation.packages.sprirp)(this)).spr_u203C_;
               int recoveredValue15 = ((com.spire.presentation.packages.sprirp)(this)).spr_u2020_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue14), (int)(0), (java.lang.Object)(recoveredValue10), (int)(0), (int)(recoveredValue15));
               ((com.spire.presentation.packages.sprirp)(this)).spr_u2026_ = recoveredValue8;
               ((com.spire.presentation.packages.sprirp)(this)).spr_u203C_ = recoveredValue10;
               return;
            }
         }
         short[] recoveredValue16 = new short[16];
         ((com.spire.presentation.packages.sprirp)(this)).spr_u2026_ = recoveredValue16;
         java.lang.Object[] recoveredValue17 = new java.lang.Object[16];
         ((com.spire.presentation.packages.sprirp)(this)).spr_u203C_ = recoveredValue17;
         return;
      }
   }

   private void spr_u3027__u2529_(int arg0) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprirp)(this)).spr_u2031_;
      int recoveredValue1 = recoveredValue0.length;
      if (arg0 == recoveredValue1) {
         return;
      } else {
         int recoveredValue2 = ((com.spire.presentation.packages.sprirp)(this)).spr_u2020_;
         if (!(arg0 >= recoveredValue2)) {
            java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprvrb.spr_u2156__u201C_((java.lang.String)(("Obmbrfkfm#qbrf%#ibsvz"))))));
            throw recoveredValue6;
         }
         if (!(arg0 <= 0)) {
            int[] recoveredValue7 = new int[arg0];
            int[] recoveredValue8 = recoveredValue7;
            java.lang.Object[] recoveredValue9 = new java.lang.Object[arg0];
            java.lang.Object[] recoveredValue10 = recoveredValue9;
            int recoveredValue11 = ((com.spire.presentation.packages.sprirp)(this)).spr_u2020_;
            if (recoveredValue11 <= 0) {
               ((com.spire.presentation.packages.sprirp)(this)).spr_u2031_ = recoveredValue8;
               ((com.spire.presentation.packages.sprirp)(this)).spr_u203C_ = recoveredValue10;
               return;
            } else {
               int[] recoveredValue12 = ((com.spire.presentation.packages.sprirp)(this)).spr_u2031_;
               int recoveredValue13 = ((com.spire.presentation.packages.sprirp)(this)).spr_u2020_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue8), (int)(0), (int)(recoveredValue13));
               java.lang.Object[] recoveredValue14 = ((com.spire.presentation.packages.sprirp)(this)).spr_u203C_;
               int recoveredValue15 = ((com.spire.presentation.packages.sprirp)(this)).spr_u2020_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue14), (int)(0), (java.lang.Object)(recoveredValue10), (int)(0), (int)(recoveredValue15));
               ((com.spire.presentation.packages.sprirp)(this)).spr_u2031_ = recoveredValue8;
               ((com.spire.presentation.packages.sprirp)(this)).spr_u203C_ = recoveredValue10;
               return;
            }
         }
         int[] recoveredValue16 = new int[16];
         ((com.spire.presentation.packages.sprirp)(this)).spr_u2031_ = recoveredValue16;
         java.lang.Object[] recoveredValue17 = new java.lang.Object[16];
         ((com.spire.presentation.packages.sprirp)(this)).spr_u203C_ = recoveredValue17;
         return;
      }
   }

   private void spr_u2547__u2522_(short arg0, java.lang.Object arg1) {
      this.spr_u2523__u2013_();
      short[] recoveredValue0 = ((com.spire.presentation.packages.sprirp)(this)).spr_u2026_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprirp)(this)).spr_u2020_;
      int recoveredValue2 = com.spire.presentation.packages.sprkpp.spr_u257B__u2523_((short[])(recoveredValue0), (int)(0), (int)(recoveredValue1), (short)(arg0));
      int recoveredValue3 = recoveredValue2;
      if (!(recoveredValue2 < 0)) {
         java.lang.IllegalArgumentException recoveredValue7 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprvrb.spr_u2156__u201C_((java.lang.String)(("{voov`~wz"))))));
         throw recoveredValue7;
      }
      int recoveredValue8 = (recoveredValue3 ^ -1);
      this.spr_u2555__u2522_((int)(recoveredValue8), (short)(arg0), (java.lang.Object)(arg1));
      return;
   }

   private void spr_u2579__u2522_(int arg0) {
      short[] recoveredValue0 = this.spr_u2026_;
      int recoveredValue1 = recoveredValue0.length;
      if (recoveredValue1 != 0) {
         short[] recoveredValue2 = this.spr_u2026_;
         int recoveredValue3 = recoveredValue2.length;
         int recoveredValue4 = (recoveredValue3 * 2);
         int recoveredValue5 = recoveredValue4;
         if (recoveredValue5 >= arg0) {
            this.spr_u2531__u2529_((int)(recoveredValue5));
            return;
         } else {
            int recoveredValue6 = arg0;
            this.spr_u2531__u2529_((int)(recoveredValue6));
            return;
         }
      } else {
         int recoveredValue7 = 16;
         if (recoveredValue7 >= arg0) {
            this.spr_u2531__u2529_((int)(recoveredValue7));
            return;
         } else {
            int recoveredValue8 = arg0;
            this.spr_u2531__u2529_((int)(recoveredValue8));
            return;
         }
      }
   }
}
